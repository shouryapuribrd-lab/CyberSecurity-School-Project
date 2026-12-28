package com.example.data

object QuizBank {
    // 36 original cybersecurity awareness questions (12 Beginner, 12 Intermediate, 12 Advanced)
    val questions: List<QuizQuestion> = listOf(
        // ---------------- BEGINNER (12) ----------------
        QuizQuestion(
            "b1", QuizLevel.BEGINNER, "UPI Safety",
            "Do you need to enter your UPI PIN to receive money into your account?",
            "क्या अपने खाते में UPI से पैसे प्राप्त करने के लिए UPI PIN डालना आवश्यक है?",
            listOf("Yes, every time", "No, generally never", "Only above ₹5,000", "Only on Sundays"),
            listOf("हाँ, हर बार", "नहीं, सामान्यतः कभी नहीं", "केवल ₹5,000 से ऊपर", "केवल रविवार को"),
            1,
            "Entering your UPI PIN authorizes money leaving your account. Receiving funds does not require your PIN.",
            "UPI PIN डालने से पैसे आपके खाते से कटते हैं, प्राप्त नहीं होते।"
        ),
        QuizQuestion(
            "b2", QuizLevel.BEGINNER, "Helpline 1930",
            "What is India's national toll-free helpline number for reporting financial cyber fraud?",
            "वित्तीय साइबर धोखाधड़ी की रिपोर्ट के लिए भारत का राष्ट्रीय टोल-फ्री नंबर क्या है?",
            listOf("100", "1930", "1800-00", "1444"),
            listOf("100", "1930", "1800-00", "1444"),
            1,
            "1930 is India's dedicated cyber financial fraud reporting helpline.",
            "1930 भारत की वित्तीय साइबर धोखाधड़ी हेल्पलाइन है।"
        ),
        QuizQuestion(
            "b3", QuizLevel.BEGINNER, "Passwords",
            "Which of these is the strongest password?",
            "इनमें से सबसे मजबूत पासवर्ड कौन सा है?",
            listOf("12345678", "rahul2026", "River!Mango_74#Sky", "password1"),
            listOf("12345678", "rahul2026", "River!Mango_74#Sky", "password1"),
            2,
            "Long passphrases mixing uppercase, lowercase, digits, and symbols are hardest to guess or brute-force.",
            "लंबा पासफ़्रेज़ जिसमें बड़े-छोटे अक्षर, अंक और चिह्न हों, सबसे सुरक्षित होता है।"
        ),
        QuizQuestion(
            "b4", QuizLevel.BEGINNER, "Phishing",
            "What is 'phishing'?",
            "'फिशिंग' (Phishing) क्या है?",
            listOf("Updating your antivirus", "Sending fake messages to steal sensitive info", "Backing up photos", "Cleaning keyboard dust"),
            listOf("एंटीवायरस अपडेट करना", "निजी जानकारी चुराने के लिए फर्जी संदेश भेजना", "फोटो बैकअप लेना", "कीबोर्ड साफ करना"),
            1,
            "Phishing tricks people into clicking malicious links or revealing passwords, OTPs, or card details.",
            "फिशिंग में ठग फर्जी लिंक या संदेश से पासवर्ड, OTP या कार्ड जानकारी चुराने की कोशिश करते हैं।"
        ),
        QuizQuestion(
            "b5", QuizLevel.BEGINNER, "OTP Safety",
            "Who should you share your banking OTP with over a phone call?",
            "फोन कॉल पर अपना बैंकिंग OTP किसके साथ साझा करना चाहिए?",
            listOf("Bank manager", "Customer care", "Prize agent", "Nobody, ever"),
            listOf("बैंक मैनेजर", "कस्टमर केयर", "इनाम एजेंट", "कभी किसी के साथ नहीं"),
            3,
            "Real banks and government officials never ask for your OTP over a call, SMS, or email.",
            "असली बैंक कभी भी कॉल या SMS पर आपका OTP नहीं मांगते।"
        ),
        QuizQuestion(
            "b6", QuizLevel.BEGINNER, "Portal",
            "Which is the official Government of India website to report cybercrime?",
            "साइबर क्राइम रिपोर्ट करने की भारत सरकार की आधिकारिक वेबसाइट कौन सी है?",
            listOf("https://cybercrime.gov.in/", "http://free-cyber-help.example", "https://report-refund.xyz", "http://police-fix.net"),
            listOf("https://cybercrime.gov.in/", "http://free-cyber-help.example", "https://report-refund.xyz", "http://police-fix.net"),
            0,
            "Always verify you are on the official .gov.in domain: https://cybercrime.gov.in/.",
            "हमेशा आधिकारिक .gov.in वेबसाइट https://cybercrime.gov.in/ का उपयोग करें।"
        ),
        QuizQuestion(
            "b7", QuizLevel.BEGINNER, "Safe Browsing",
            "What does HTTPS at the start of a website URL mainly indicate?",
            "वेबसाइट URL में HTTPS मुख्य रूप से क्या दर्शाता है?",
            listOf("Free Wi-Fi", "Encrypted connection between browser and site", "Guaranteed zero scams", "Faster battery charging"),
            listOf("फ्री Wi-Fi", "ब्राउज़र और साइट के बीच एन्क्रिप्टेड कनेक्शन", "धोखाधड़ी असंभव", "तेज़ बैटरी चार्जिंग"),
            1,
            "HTTPS encrypts data in transit, though you must still verify the website domain is legitimate.",
            "HTTPS डेटा ट्रांसफर को एन्क्रिप्ट करता है, फिर भी डोमेन की जांच ज़रूरी है।"
        ),
        QuizQuestion(
            "b8", QuizLevel.BEGINNER, "2FA",
            "What does 2FA stand for?",
            "2FA का पूरा नाम क्या है?",
            listOf("Two-File Archive", "Two-Factor Authentication", "Twice Fast App", "Total Firewall Access"),
            listOf("Two-File Archive", "Two-Factor Authentication", "Twice Fast App", "Total Firewall Access"),
            1,
            "2FA adds a second verification step beyond your password.",
            "2FA पासवर्ड के अलावा दूसरी सुरक्षा परत जोड़ता है।"
        ),
        QuizQuestion(
            "b9", QuizLevel.BEGINNER, "Payments",
            "A customer shows a payment screenshot, but your bank app shows no credit. You should:",
            "ग्राहक भुगतान का स्क्रीनशॉट दिखाता है पर आपके बैंक ऐप में पैसे नहीं आए हैं। आप क्या करेंगे?",
            listOf("Trust the screenshot", "Verify inside your own bank/UPI app first", "Delete your UPI app", "Share your PIN"),
            listOf("स्क्रीनशॉट मान लेंगे", "पहले अपने बैंक/UPI ऐप में पुष्टि करेंगे", "अपना ऐप हटा देंगे", "PIN साझा करेंगे"),
            1,
            "Payment screenshots are easily faked. Always confirm inside your own bank or UPI app.",
            "स्क्रीनशॉट नकली हो सकते हैं; हमेशा अपने बैंक ऐप में पुष्टि करें।"
        ),
        QuizQuestion(
            "b10", QuizLevel.BEGINNER, "Updates",
            "Why should you install phone OS and app security updates promptly?",
            "फोन OS और ऐप अपडेट समय पर क्यों करने चाहिए?",
            listOf("To patch known security vulnerabilities", "To weaken your password", "To disable screen lock", "To share contacts publicly"),
            listOf("सुरक्षा कमजोरियों को ठीक करने के लिए", "पासवर्ड कमजोर करने के लिए", "स्क्रीन लॉक बंद करने के लिए", "कॉन्टैक्ट सार्वजनिक करने के लिए"),
            0,
            "Updates fix flaws attackers actively try to exploit.",
            "अपडेट उन कमियों को बंद करते हैं जिनका हैकर फायदा उठा सकते हैं।"
        ),
        QuizQuestion(
            "b11", QuizLevel.BEGINNER, "Apps",
            "Where is the safest place to download Android apps?",
            "Android ऐप डाउनलोड करने का सबसे सुरक्षित स्थान कौन सा है?",
            listOf("Random Telegram ZIPs", "SMS download links", "Official Google Play Store", "Unknown pop-up ads"),
            listOf("टेलीग्राम ZIP फाइल", "SMS लिंक", "आधिकारिक Google Play Store", "पॉप-अप विज्ञापन"),
            2,
            "Official stores perform security scanning; random APKs often hide spyware.",
            "आधिकारिक स्टोर ऐप की सुरक्षा जांच करते हैं जबकि अनजान APK में मैलवेयर हो सकता है।"
        ),
        QuizQuestion(
            "b12", QuizLevel.BEGINNER, "Social Media",
            "Which detail is safest NOT to post publicly on social media?",
            "इनमें से कौन सी जानकारी सोशल मीडिया पर सार्वजनिक रूप से न डालना सबसे सुरक्षित है?",
            listOf("Favorite book", "School exam photo with boarding pass/ID number", "Drawing artwork", "Cricket match opinion"),
            listOf("पसंदीदा किताब", "बोर्डिंग पास या ID नंबर वाली फोटो", "आपकी पेंटिंग", "क्रिकेट पर राय"),
            1,
            "IDs, phone numbers, addresses, and boarding passes can enable identity theft and scams.",
            "ID नंबर, फोन नंबर और बोर्डिंग पास से पहचान की चोरी हो सकती है।"
        ),

        // ---------------- INTERMEDIATE (12) ----------------
        QuizQuestion(
            "i1", QuizLevel.INTERMEDIATE, "CIA Triad",
            "In cybersecurity, which pillar ensures data is NOT altered without authorization?",
            "साइबर सुरक्षा के CIA ट्रायड में कौन सा स्तंभ डेटा को अनधिकृत बदलाव से बचाता है?",
            listOf("Confidentiality", "Integrity", "Availability", "Latency"),
            listOf("गोपनीयता (Confidentiality)", "अखंडता (Integrity)", "उपलब्धता (Availability)", "लेटेंसी"),
            1,
            "Integrity ensures information remains accurate, complete, and untampered.",
            "अखंडता (Integrity) सुनिश्चित करती है कि डेटा के साथ छेड़छाड़ नहीं हुई है।"
        ),
        QuizQuestion(
            "i2", QuizLevel.INTERMEDIATE, "Communication",
            "What does End-to-End Encryption (E2EE) guarantee?",
            "एंड-टू-एंड एन्क्रिप्शन (E2EE) क्या सुनिश्चित करता है?",
            listOf("Messages never use internet", "Only sender and intended recipient can read message content", "Messages auto-translate", "Free SMS forever"),
            listOf("इंटरनेट नहीं लगता", "केवल भेजने और पाने वाले ही संदेश पढ़ सकते हैं", "संदेश अपने-आप अनुवाद होते हैं", "मुफ्त SMS"),
            1,
            "E2EE prevents intermediate servers and network eavesdroppers from reading plaintext messages.",
            "E2EE में बीच के सर्वर भी आपका असली संदेश नहीं पढ़ सकते।"
        ),
        QuizQuestion(
            "i3", QuizLevel.INTERMEDIATE, "Payment Scams",
            "Why do scammers ask victims to install AnyDesk or similar remote apps?",
            "ठग पीड़ितों से AnyDesk जैसे रिमोट ऐप क्यों इंस्टॉल करवाते हैं?",
            listOf("To boost Wi-Fi speed", "To view the victim's screen and capture OTPs/banking info", "To free storage space", "To verify KYC officially"),
            listOf("Wi-Fi स्पीड बढ़ाने के लिए", "स्क्रीन लाइव देखकर OTP और बैंकिंग जानकारी चुराने के लिए", "स्टोरेज बढ़ाने के लिए", "आधिकारिक KYC के लिए"),
            1,
            "Remote screen-sharing exposes your OTP notifications and banking apps in real time.",
            "स्क्रीन-शेयरिंग से ठग आपके OTP और बैंकिंग ऐप्स लाइव देख सकते हैं।"
        ),
        QuizQuestion(
            "i4", QuizLevel.INTERMEDIATE, "Cryptography",
            "Why is Base64 NOT considered encryption?",
            "Base64 को एन्क्रिप्शन क्यों नहीं माना जाता?",
            listOf("It only works on phones", "It requires no secret key and anyone can decode it instantly", "It deletes characters", "It is too slow"),
            listOf("केवल फोन पर काम करता है", "इसमें कोई गुप्त कुंजी नहीं लगती और कोई भी डिकोड कर सकता है", "अक्षर मिटाता है", "बहुत धीमा है"),
            1,
            "Base64 is encoding for data transport, providing zero confidentiality.",
            "Base64 सिर्फ एन्कोडिंग है, इसमें कोई सुरक्षा या गुप्त कुंजी नहीं होती।"
        ),
        QuizQuestion(
            "i5", QuizLevel.INTERMEDIATE, "Public Wi-Fi",
            "Which action is riskiest on an unsecured open public Wi-Fi network?",
            "ओपन पब्लिक Wi-Fi पर सबसे जोखिम भरा कार्य कौन सा है?",
            listOf("Reading a public weather page", "Logging into net banking without protection", "Checking bus schedule", "Viewing a static wiki article"),
            listOf("मौसम देखना", "बिना सुरक्षा के नेट बैंकिंग लॉगिन करना", "बस का समय देखना", "सार्वजनिक लेख पढ़ना"),
            1,
            "Sensitive banking sessions should never occur over untrusted open Wi-Fi hotspots.",
            "अनजान पब्लिक Wi-Fi पर नेट बैंकिंग या UPI का उपयोग जोखिम भरा है।"
        ),
        QuizQuestion(
            "i6", QuizLevel.INTERMEDIATE, "Helpline 1930",
            "Which statement about reporting financial fraud to 1930 is TRUE?",
            "1930 हेल्पलाइन पर वित्तीय धोखाधड़ी रिपोर्ट करने के बारे में कौन सा कथन सही है?",
            listOf("Reporting guarantees 100% instant refund", "Prompt reporting improves freeze chances, though recovery is not guaranteed", "You must wait 30 days first", "You must pay an agent fee"),
            listOf("100% तुरंत रिफंड की गारंटी है", "तुरंत रिपोर्ट करने से फंड फ्रीज़ की संभावना बढ़ती है पर वापसी की गारंटी नहीं", "30 दिन इंतजार करना होगा", "एजेंट शुल्क देना होगा"),
            1,
            "1930 is free and time-sensitive; acting quickly improves fund-freezing odds but cannot guarantee recovery.",
            "1930 निःशुल्क सेवा है; जल्दी रिपोर्ट करने से लाभ होता है पर वापसी की गारंटी नहीं होती।"
        ),
        QuizQuestion(
            "i7", QuizLevel.INTERMEDIATE, "Malware",
            "What type of malware encrypts a victim's files and demands payment for decryption?",
            "कौन सा मैलवेयर फाइलों को एन्क्रिप्ट करके पैसे की मांग करता है?",
            listOf("Adware", "Ransomware", "Cookie", "Firewall"),
            listOf("एडवेयर", "रैनसमवेयर (Ransomware)", "कुकी", "फायरवॉल"),
            1,
            "Offline backups are the strongest defence against ransomware extortion.",
            "रैनसमवेयर से बचाव का सबसे अच्छा उपाय नियमित ऑफ़लाइन बैकअप है।"
        ),
        QuizQuestion(
            "i8", QuizLevel.INTERMEDIATE, "Smishing",
            "Phishing attacks delivered specifically through SMS text messages are called:",
            "SMS के माध्यम से होने वाले फिशिंग हमले को क्या कहा जाता है?",
            listOf("Smishing", "Caching", "Patching", "Mirroring"),
            listOf("स्मिशिंग (Smishing)", "कैशिंग", "पैचिंग", "मिररिंग"),
            0,
            "Smishing combines 'SMS' and 'phishing'. Voice call scams are called vishing.",
            "SMS फिशिंग को स्मिशिंग और कॉल फिशिंग को विशिंग कहते हैं।"
        ),
        QuizQuestion(
            "i9", QuizLevel.INTERMEDIATE, "Passwords",
            "What is the biggest danger of reusing the same password on many websites?",
            "एक ही पासवर्ड कई वेबसाइटों पर उपयोग करने का सबसे बड़ा खतरा क्या है?",
            listOf("Faster typing", "Credential stuffing: one breach compromises all your other accounts", "Better memory", "Free cloud storage"),
            listOf("तेज़ टाइपिंग", "एक साइट लीक होने से आपके सभी खाते खतरे में पड़ जाना", "बेहतर याददाश्त", "फ्री स्टोरेज"),
            1,
            "Attackers automatically test leaked email/password pairs across banking and social services.",
            "हमलावर लीक हुए पासवर्ड को दूसरे बैंकिंग और सोशल खातों पर आज़माते हैं।"
        ),
        QuizQuestion(
            "i10", QuizLevel.INTERMEDIATE, "Social Engineering",
            "Which psychological tactic do scammers rely on most in urgent KYC scams?",
            "KYC स्कैम में ठग किस मानसिक चाल का सबसे अधिक उपयोग करते हैं?",
            listOf("Calm patience", "Fear and artificial urgency", "Academic citations", "Open transparency"),
            listOf("धैर्य", "डर और नकली जल्दीबाज़ी", "अकादमिक प्रमाण", "पारदर्शिता"),
            1,
            "Creating panic ('account blocked in 2 hours!') stops victims from checking facts.",
            "डर और जल्दीबाज़ी पैदा करके ठग लोगों को सोचने का समय नहीं देते।"
        ),
        QuizQuestion(
            "i11", QuizLevel.INTERMEDIATE, "Hashing",
            "Why do modern services store password HASHES instead of plaintext passwords?",
            "आधुनिक वेबसाइट पासवर्ड को सामान्य टेक्स्ट के बजाय HASH में क्यों सेव करती हैं?",
            listOf("Hashes are one-way and cannot be directly reversed to the original password", "Hashes are shorter to email", "Hashes show passwords publicly", "Hashes bypass 2FA"),
            listOf("हैश एक-तरफ़ा होता है और सीधे असली पासवर्ड में नहीं बदला जा सकता", "ईमेल के लिए छोटा होता है", "सार्वजनिक दिखाने के लिए", "2FA हटाने के लिए"),
            0,
            "Even if a database leaks, strong salted hashes protect users' actual passwords.",
            "डेटाबेस लीक होने पर भी मजबूत हैश असली पासवर्ड की रक्षा करता है।"
        ),
        QuizQuestion(
            "i12", QuizLevel.INTERMEDIATE, "QR Fraud",
            "If you receive a UPI 'Collect Request' promising a refund, clicking Approve & entering PIN will:",
            "यदि 'रिफंड' लिखी UPI कलेक्ट रिक्वेस्ट को स्वीकार कर PIN डालें तो क्या होगा?",
            listOf("Deposit money into your account", "Debit money OUT of your bank account", "Double your cashback", "Block the scammer"),
            listOf("पैसे आपके खाते में आएंगे", "पैसे आपके खाते से कट जाएंगे", "कैशबैक दोगुना होगा", "ठग ब्लॉक होगा"),
            1,
            "Approving a collect request with your UPI PIN always debits your account.",
            "कलेक्ट रिक्वेस्ट स्वीकार कर PIN डालने से हमेशा आपके खाते से पैसे कटते हैं।"
        ),

        // ---------------- ADVANCED (12) ----------------
        QuizQuestion(
            "a1", QuizLevel.ADVANCED, "Cryptography",
            "Why is Caesar Cipher completely unsuitable for real-world secure messaging?",
            "असली सुरक्षित संचार के लिए Caesar Cipher क्यों पूरी तरह अनुपयुक्त है?",
            listOf("It has only 25 possible keys and falls instantly to brute-force or frequency analysis", "It requires quantum computers", "It is blocked on Android", "It only works with images"),
            listOf("इसमें केवल 25 संभावित कुंजियां हैं जिन्हें तुरंत तोड़ा जा सकता है", "क्वांटम कंप्यूटर चाहिए", "Android पर ब्लॉक है", "केवल छवियों पर काम करता है"),
            0,
            "Classic substitution ciphers are purely educational; real apps use AES-256 or ChaCha20.",
            "Caesar Cipher केवल सीखने के लिए है; वास्तविक सुरक्षा AES-256 जैसी तकनीक से मिलती है।"
        ),
        QuizQuestion(
            "a2", QuizLevel.ADVANCED, "Network Security",
            "In a Man-in-the-Middle (MitM) attack on rogue public Wi-Fi, an attacker attempts to:",
            "फर्जी पब्लिक Wi-Fi पर Man-in-the-Middle (MitM) हमले में हमलावर क्या करने की कोशिश करता है?",
            listOf("Intercept and possibly alter traffic between user and server", "Repair the router antenna", "Increase mobile RAM", "Upgrade TLS 1.3"),
            listOf("यूज़र और सर्वर के बीच के डेटा को बीच में पकड़ना या बदलना", "राउटर ठीक करना", "RAM बढ़ाना", "TLS 1.3 अपडेट करना"),
            0,
            "Proper HTTPS/TLS certificate validation prevents most MitM interception.",
            "सही HTTPS/TLS सर्टिफिकेट जांच MitM हमलों को रोकने में मदद करती है।"
        ),
        QuizQuestion(
            "a3", QuizLevel.ADVANCED, "Authentication",
            "Which 2FA method offers the strongest resistance against phishing websites?",
            "फिशिंग वेबसाइटों के खिलाफ कौन सा 2FA तरीका सबसे मजबूत सुरक्षा देता है?",
            listOf("SMS OTP", "Email magic link", "FIDO2 hardware key / Passkey", "Security question (pet name)"),
            listOf("SMS OTP", "ईमेल लिंक", "FIDO2 हार्डवेयर कुंजी / पासकी", "सुरक्षा प्रश्न"),
            2,
            "Passkeys and FIDO2 keys cryptographically bind authentication to the genuine domain origin.",
            "पासकी और FIDO2 कुंजियां असली वेबसाइट डोमेन को क्रिप्टोग्राफिक रूप से सत्यापित करती हैं।"
        ),
        QuizQuestion(
            "a4", QuizLevel.ADVANCED, "Secure Coding",
            "What is the most reliable defence against SQL Injection in backend databases?",
            "बैकएंड डेटाबेस में SQL Injection रोकने का सबसे विश्वसनीय तरीका क्या है?",
            listOf("Hiding error pop-ups", "Parameterized queries / prepared statements", "Using longer table names", "Changing UI colors"),
            listOf("एरर छुपाना", "पैरामीटराइज़्ड क्वेरी / प्रीपेयर्ड स्टेटमेंट्स", "बड़े टेबल नाम", "UI रंग बदलना"),
            1,
            "Parameterized queries separate SQL code from untrusted user input.",
            "पैरामीटराइज़्ड क्वेरी यूज़र इनपुट को SQL कमांड से अलग रखती हैं।"
        ),
        QuizQuestion(
            "a5", QuizLevel.ADVANCED, "Cryptography",
            "Which property defines a cryptographic hash function like SHA-256?",
            "SHA-256 जैसे क्रिप्टोग्राफिक हैश फ़ंक्शन की मुख्य विशेषता क्या है?",
            listOf("Same key encrypts and decrypts", "Deterministic, fixed-length output and collision-resistant one-way design", "Reversible with shift slider", "Outputs plain English words"),
            listOf("एक ही कुंजी से एन्क्रिप्ट/डिक्रिप्ट", "निश्चित लंबाई, एक-तरफ़ा और कोलिज़न-प्रतिरोधी आउटपुट", "शिफ्ट स्लाइडर से रिवर्स", "साधारण शब्द आउटपुट"),
            1,
            "Even a 1-character input change completely transforms a SHA-256 digest (avalanche effect).",
            "इनपुट में एक अक्षर बदलने पर भी SHA-256 आउटपुट पूरी तरह बदल जाता है।"
        ),
        QuizQuestion(
            "a6", QuizLevel.ADVANCED, "Privacy",
            "What principle states an app should request ONLY the minimum permissions needed for its feature?",
            "कौन सा सिद्धांत कहता है कि ऐप को केवल ज़रूरी न्यूनतम अनुमतियां ही मांगनी चाहिए?",
            listOf("Least Privilege", "Open Access", "Max Exposure", "Trust Everything"),
            listOf("न्यूनतम विशेषाधिकार (Least Privilege)", "ओपन एक्सेस", "अधिकतम एक्सपोज़र", "सब पर भरोसा"),
            0,
            "Least privilege drastically reduces the blast radius if an app or account is compromised.",
            "न्यूनतम विशेषाधिकार से ऐप या खाता हैक होने पर नुकसान सीमित रहता है।"
        ),
        QuizQuestion(
            "a7", QuizLevel.ADVANCED, "Domain Spoofing",
            "Why is `https://mybank.com.verify-login.example` NOT owned by `mybank.com`?",
            "`https://mybank.com.verify-login.example` असल में `mybank.com` की वेबसाइट क्यों नहीं है?",
            listOf("Because the registrable domain is `verify-login.example` and `mybank.com` is just a subdomain trick", "Because HTTPS is lowercase", "Because dots are banned", "Because it lacks numbers"),
            listOf("क्योंकि असली डोमेन `verify-login.example` है और `mybank.com` सिर्फ सबडोमेन है", "HTTPS छोटा लिखा है", "डॉट प्रतिबंधित हैं", "संख्या नहीं है"),
            0,
            "Always read a URL's root domain from right to left before the first single slash `/`.",
            "URL में पहले `/` से पहले दाईं से बाईं ओर असली डोमेन पढ़ें।"
        ),
        QuizQuestion(
            "a8", QuizLevel.ADVANCED, "UPI Security",
            "When verifying a UPI payment after fraud, which identifier is most helpful to provide on 1930 / bank dispute?",
            "धोखाधड़ी की रिपोर्ट 1930 और बैंक में दर्ज करते समय कौन सा नंबर सबसे उपयोगी होता है?",
            listOf("Phone brightness level", "12-digit UTR / Transaction Reference Number", "Wallpapers used", "Wi-Fi icon color"),
            listOf("फोन ब्राइटनेस", "12 अंकों का UTR / ट्रांज़ैक्शन रेफरेंस नंबर", "वॉलपेपर", "Wi-Fi रंग"),
            1,
            "The UTR number uniquely traces interbank fund movement so banks can investigate quickly.",
            "UTR नंबर से बैंक लेनदेन के मार्ग को तुरंत ट्रैक कर सकते हैं।"
        ),
        QuizQuestion(
            "a9", QuizLevel.ADVANCED, "Account Safety",
            "What is 'SIM Swap' fraud?",
            "'SIM स्वाप' (SIM Swap) धोखाधड़ी क्या है?",
            listOf("Changing phone cover", "Fraudsters tricking a carrier into moving your mobile number to their SIM to intercept OTPs", "Turning on airplane mode", "Using dual SIM"),
            listOf("फोन कवर बदलना", "ठगों द्वारा आपका मोबाइल नंबर अपने SIM पर ट्रांसफर करवाकर OTP चुराना", "एयरप्लेन मोड", "डुअल SIM चलाना"),
            1,
            "Sudden loss of cellular signal with no outage can be an early warning of SIM swap fraud.",
            "बिना कारण अचानक मोबाइल नेटवर्क गायब होना SIM स्वाप का संकेत हो सकता है।"
        ),
        QuizQuestion(
            "a10", QuizLevel.ADVANCED, "Crypto Concepts",
            "In asymmetric (public-key) encryption, a message encrypted with Alice's PUBLIC key can be decrypted by:",
            "असममित (पब्लिक-की) एन्क्रिप्शन में Alice की PUBLIC कुंजी से एन्क्रिप्ट डेटा कौन डिक्रिप्ट कर सकता है?",
            listOf("Anyone on the internet", "Only Alice's matching PRIVATE key", "The ISP server", "Base64 decoder"),
            listOf("इंटरनेट पर कोई भी", "केवल Alice की निजी (PRIVATE) कुंजी", "ISP सर्वर", "Base64 डिकोडर"),
            1,
            "Public keys encrypt/verify; private keys decrypt/sign and must never be shared.",
            "पब्लिक की से एन्क्रिप्ट डेटा केवल उसकी मैचिंग प्राइवेट की से ही खुलता है।"
        ),
        QuizQuestion(
            "a11", QuizLevel.ADVANCED, "AI Safety",
            "Why should you never paste passwords, OTPs, or bank statements into an AI chatbot?",
            "AI चैटबॉट में कभी भी पासवर्ड, OTP या बैंक स्टेटमेंट क्यों नहीं पेस्ट करने चाहिए?",
            listOf("To preserve privacy and prevent accidental exposure of sensitive secrets", "AI dislikes numbers", "It drains speaker volume", "It resets screen rotation"),
            listOf("गोपनीयता बचाने और संवेदनशील डेटा लीक होने से रोकने के लिए", "AI को नंबर पसंद नहीं", "स्पीकर कम होता है", "रोटेशन रुकता है"),
            0,
            "Treat AI tools like any external cloud service: never share credentials, PINs, OTPs, or private financial docs.",
            "AI चैट में कभी भी पासवर्ड, OTP, PIN या निजी वित्तीय दस्तावेज़ साझा न करें।"
        ),
        QuizQuestion(
            "a12", QuizLevel.ADVANCED, "Defense in Depth",
            "What does 'Defense in Depth' mean in cybersecurity architecture?",
            "साइबर सुरक्षा में 'Defense in Depth' का क्या अर्थ है?",
            listOf("Relying on one giant password", "Layering multiple independent controls (2FA, updates, encryption, backups, awareness)", "Turning off internet forever", "Deleting firewalls"),
            listOf("केवल एक बड़े पासवर्ड पर निर्भर रहना", "कई स्वतंत्र सुरक्षा परतें (2FA, अपडेट, एन्क्रिप्शन, बैकअप, जागरूकता) जोड़ना", "इंटरनेट बंद करना", "फायरवॉल हटाना"),
            1,
            "Multiple overlapping layers ensure that if one fails, another still protects your data.",
            "एक परत विफल होने पर भी दूसरी परतें आपके डेटा को सुरक्षित रखती हैं।"
        )
    )

    fun questionsForLevel(level: QuizLevel): List<QuizQuestion> =
        questions.filter { it.level == level }.shuffled()
}
