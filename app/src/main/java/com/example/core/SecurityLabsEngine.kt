package com.example.core

import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import kotlin.math.log2
import kotlin.math.pow

enum class PasswordCategory(val labelEn: String, val labelHi: String, val level: Int) {
    EMPTY("Enter a password", "पासवर्ड दर्ज करें", 0),
    VERY_WEAK("Very Weak", "बहुत कमजोर", 1),
    WEAK("Weak", "कमजोर", 2),
    MODERATE("Moderate", "मध्यम", 3),
    STRONG("Strong", "मजबूत", 4),
    VERY_STRONG("Very Strong", "अत्यंत मजबूत", 5),
}

data class PasswordAnalysis(
    val score: Int, // 0..100
    val category: PasswordCategory,
    val length: Int,
    val upperCount: Int,
    val lowerCount: Int,
    val digitCount: Int,
    val symbolCount: Int,
    val hasLower: Boolean,
    val hasUpper: Boolean,
    val hasDigit: Boolean,
    val hasSymbol: Boolean,
    val hasCommonPattern: Boolean,
    val hasRepeatChars: Boolean,
    val hasSequentialPattern: Boolean,
    val hasYearPattern: Boolean,
    val detectedWarningsEn: List<String>,
    val detectedWarningsHi: List<String>,
    val entropyBits: Double,
    val fastHashCrackEstimate: String,
    val slowHashCrackEstimate: String,
    val suggestionsEn: List<String>,
    val suggestionsHi: List<String>,
)

object SecurityLabsEngine {
    private val secureRandom = SecureRandom()

    private val commonWeakPatterns = listOf(
        "password", "passw0rd", "123456", "12345678", "12345", "qwerty", "asdf",
        "zxcv", "admin", "welcome", "india", "iloveyou", "abc123", "pass123",
        "letmein", "000000", "111111", "dragon", "login", "student", "cyber"
    )

    private val sequentialChunks = listOf(
        "abc", "bcd", "cde", "def", "efg", "fgh", "ghi", "hij", "ijk",
        "012", "123", "234", "345", "456", "567", "678", "789",
        "987", "876", "765", "654", "543", "432", "321", "210",
        "qwe", "wer", "ert", "rty", "asd", "sdf", "dfg", "zxc"
    )

    private val passphraseWords = listOf(
        "Lotus", "River", "Tiger", "Cloud", "Mango", "Shield", "Cedar", "Orbit",
        "Coral", "Falcon", "Amber", "Spark", "Pebble", "Breeze", "Lantern", "Summit",
        "Banyan", "Quartz", "Harbor", "Prism", "Comet", "Silver", "Maple", "Canyon"
    )

    private val yearRegex = Regex("(19\\d{2}|20\\d{2})")
    private val repeatRegex = Regex("(.)\\1{2,}")

    // 100% local in-memory analysis — never logged, saved, or transmitted.
    fun analyzePassword(input: String): PasswordAnalysis {
        if (input.isEmpty()) {
            return PasswordAnalysis(
                score = 0,
                category = PasswordCategory.EMPTY,
                length = 0,
                upperCount = 0,
                lowerCount = 0,
                digitCount = 0,
                symbolCount = 0,
                hasLower = false,
                hasUpper = false,
                hasDigit = false,
                hasSymbol = false,
                hasCommonPattern = false,
                hasRepeatChars = false,
                hasSequentialPattern = false,
                hasYearPattern = false,
                detectedWarningsEn = emptyList(),
                detectedWarningsHi = emptyList(),
                entropyBits = 0.0,
                fastHashCrackEstimate = "—",
                slowHashCrackEstimate = "—",
                suggestionsEn = listOf("Type a sample password or use the local generator above. Never enter your real banking password."),
                suggestionsHi = listOf("नमूना पासवर्ड टाइप करें या ऊपर दिया लोकल जनरेटर उपयोग करें। अपना असली बैंकिंग पासवर्ड कभी न डालें।"),
            )
        }

        val upperCount = input.count { it.isUpperCase() }
        val lowerCount = input.count { it.isLowerCase() }
        val digitCount = input.count { it.isDigit() }
        val symbolCount = input.count { !it.isLetterOrDigit() }

        val hasLower = lowerCount > 0
        val hasUpper = upperCount > 0
        val hasDigit = digitCount > 0
        val hasSymbol = symbolCount > 0

        val lower = input.lowercase()
        val hasCommon = commonWeakPatterns.any { lower.contains(it) }
        val hasRepeat = repeatRegex.containsMatchIn(input)
        val hasSequential = sequentialChunks.any { lower.contains(it) }
        val hasYear = yearRegex.containsMatchIn(input)

        val warningsEn = mutableListOf<String>()
        val warningsHi = mutableListOf<String>()
        if (hasCommon) {
            warningsEn.add("Contains a commonly breached word or predictable password pattern.")
            warningsHi.add("इसमें आमतौर पर लीक होने वाला कमजोर शब्द या पैटर्न है।")
        }
        if (hasSequential) {
            warningsEn.add("Contains keyboard or sequential pattern (e.g., '123', 'abc', 'qwe').")
            warningsHi.add("इसमें क्रमिक या कीबोर्ड पैटर्न (जैसे '123', 'abc', 'qwe') है।")
        }
        if (hasRepeat) {
            warningsEn.add("Contains 3+ repeated characters in a row.")
            warningsHi.add("एक ही अक्षर लगातार 3 या अधिक बार दोहराया गया है।")
        }
        if (hasYear) {
            warningsEn.add("Contains a calendar year (easy for targeted guessing attacks).")
            warningsHi.add("इसमें वर्ष (जैसे 2025/2026) है जिसका अनुमान लगाना आसान होता है।")
        }

        var pool = 0
        if (hasLower) pool += 26
        if (hasUpper) pool += 26
        if (hasDigit) pool += 10
        if (hasSymbol) pool += 32
        if (pool == 0) pool = 1

        var entropy = input.length * log2(pool.toDouble())
        if (hasCommon) entropy *= 0.55
        if (hasSequential) entropy *= 0.80
        if (hasRepeat) entropy *= 0.82
        if (hasYear) entropy *= 0.88
        entropy = entropy.coerceAtLeast(if (input.isEmpty()) 0.0 else 4.0)

        var score = 0
        score += (input.length * 4).coerceAtMost(40)
        val diversityCount = listOf(hasLower, hasUpper, hasDigit, hasSymbol).count { it }
        score += diversityCount * 12
        if (input.length >= 12) score += 8
        if (input.length >= 16) score += 4
        if (hasCommon) score -= 28
        if (hasSequential) score -= 14
        if (hasRepeat) score -= 12
        if (hasYear) score -= 8
        score = score.coerceIn(5, 100)

        val category = when {
            score < 28 -> PasswordCategory.VERY_WEAK
            score < 48 -> PasswordCategory.WEAK
            score < 68 -> PasswordCategory.MODERATE
            score < 85 -> PasswordCategory.STRONG
            else -> PasswordCategory.VERY_STRONG
        }

        val suggestionsEn = mutableListOf<String>()
        val suggestionsHi = mutableListOf<String>()
        if (input.length < 12) {
            suggestionsEn.add("Increase length to at least 12–16 characters (length matters most).")
            suggestionsHi.add("लंबाई कम से कम 12–16 अक्षर रखें (लंबाई सबसे महत्वपूर्ण है)।")
        }
        if (!hasUpper) {
            suggestionsEn.add("Add uppercase letters (A–Z).")
            suggestionsHi.add("बड़े अक्षर (A–Z) जोड़ें।")
        }
        if (!hasLower) {
            suggestionsEn.add("Add lowercase letters (a–z).")
            suggestionsHi.add("छोटे अक्षर (a–z) जोड़ें।")
        }
        if (!hasDigit) {
            suggestionsEn.add("Insert random digits (0–9) in unpredictable places.")
            suggestionsHi.add("अंक (0–9) अलग-अलग स्थानों पर जोड़ें।")
        }
        if (!hasSymbol) {
            suggestionsEn.add("Add special symbols like !, @, #, %, _, or ~.")
            suggestionsHi.add("विशेष चिह्न जैसे !, @, #, %, _ या ~ जोड़ें।")
        }
        if (hasCommon || hasSequential) {
            suggestionsEn.add("Swap out common words and keyboard runs for unrelated random words.")
            suggestionsHi.add("सामान्य शब्दों और '123/abc' के बजाय असंबंधित शब्द चुनें।")
        }
        if (hasYear) {
            suggestionsEn.add("Avoid birth years or current calendar years.")
            suggestionsHi.add("जन्म वर्ष या वर्तमान वर्ष लिखने से बचें।")
        }
        if (suggestionsEn.isEmpty()) {
            suggestionsEn.add("Outstanding strength! Store uniquely in a password manager and keep 2FA enabled.")
            suggestionsHi.add("उत्कृष्ट मजबूती! इसे केवल एक ही खाते में उपयोग करें और 2FA चालू रखें।")
        }

        return PasswordAnalysis(
            score = score,
            category = category,
            length = input.length,
            upperCount = upperCount,
            lowerCount = lowerCount,
            digitCount = digitCount,
            symbolCount = symbolCount,
            hasLower = hasLower,
            hasUpper = hasUpper,
            hasDigit = hasDigit,
            hasSymbol = hasSymbol,
            hasCommonPattern = hasCommon,
            hasRepeatChars = hasRepeat,
            hasSequentialPattern = hasSequential,
            hasYearPattern = hasYear,
            detectedWarningsEn = warningsEn,
            detectedWarningsHi = warningsHi,
            entropyBits = entropy,
            fastHashCrackEstimate = formatDuration(2.0.pow((entropy - 1.0).coerceAtLeast(0.0)) / 1e10),
            slowHashCrackEstimate = formatDuration(2.0.pow((entropy - 1.0).coerceAtLeast(0.0)) / 1e4),
            suggestionsEn = suggestionsEn,
            suggestionsHi = suggestionsHi,
        )
    }

    // Local SecureRandom password generator (100% on-device)
    fun generateRandomPassword(length: Int = 16): String {
        val safeLen = length.coerceIn(12, 24)
        val upper = "ABCDEFGHJKLMNPQRSTUVWXYZ"
        val lower = "abcdefghijkmnopqrstuvwxyz"
        val digits = "23456789"
        val symbols = "!@#$%&*_+-="
        val all = upper + lower + digits + symbols

        val chars = mutableListOf(
            upper[secureRandom.nextInt(upper.length)],
            lower[secureRandom.nextInt(lower.length)],
            digits[secureRandom.nextInt(digits.length)],
            symbols[secureRandom.nextInt(symbols.length)]
        )
        while (chars.size < safeLen) {
            chars.add(all[secureRandom.nextInt(all.length)])
        }
        chars.shuffle(secureRandom)
        return chars.joinToString("")
    }

    // Local memorable passphrase generator
    fun generatePassphrase(): String {
        val seps = listOf("-", "_", "!", "#")
        val picked = mutableListOf<String>()
        repeat(3) {
            picked.add(passphraseWords[secureRandom.nextInt(passphraseWords.size)])
        }
        val sep = seps[secureRandom.nextInt(seps.size)]
        val num = 10 + secureRandom.nextInt(89)
        return "${picked[0]}$sep${picked[1]}$sep${picked[2]}$num!"
    }

    private fun formatDuration(seconds: Double): String = when {
        seconds < 1 -> "Instant (< 1 sec)"
        seconds < 60 -> "${seconds.toInt()} sec"
        seconds < 3600 -> "${(seconds / 60).toInt()} min"
        seconds < 86_400 -> "${(seconds / 3600).toInt()} hrs"
        seconds < 31_536_000 -> "${(seconds / 86_400).toInt()} days"
        seconds < 3.1536e9 -> "${(seconds / 31_536_000).toInt()} yrs"
        seconds < 3.1536e12 -> "${(seconds / 3.1536e9).toInt()}K+ yrs"
        else -> "Centuries+"
    }

    // Educational Caesar cipher (NOT secure for real-world communication)
    fun caesarTransform(text: String, shift: Int, decrypt: Boolean): String {
        val normShift = ((if (decrypt) -shift else shift) % 26 + 26) % 26
        return buildString(text.length) {
            for (ch in text) {
                when (ch) {
                    in 'A'..'Z' -> append(((ch - 'A' + normShift) % 26 + 'A'.code).toChar())
                    in 'a'..'z' -> append(((ch - 'a' + normShift) % 26 + 'a'.code).toChar())
                    else -> append(ch)
                }
            }
        }
    }

    // Educational Base64 encoding/decoding (encoding is NOT encryption)
    fun base64Encode(text: String): String {
        return try {
            Base64.getEncoder().encodeToString(text.toByteArray(Charsets.UTF_8))
        } catch (_: Exception) {
            "Encoding error"
        }
    }

    fun base64Decode(encoded: String): String {
        return try {
            String(Base64.getDecoder().decode(encoded.trim()), Charsets.UTF_8)
        } catch (_: Exception) {
            "Invalid Base64 input"
        }
    }

    // Educational SHA-256 one-way hash demonstration
    fun sha256Hex(text: String): String {
        if (text.isEmpty()) return ""
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(text.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }
}
