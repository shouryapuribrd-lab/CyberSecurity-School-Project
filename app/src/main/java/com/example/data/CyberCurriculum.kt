package com.example.data

object CyberCurriculum {
    val modules: List<LearningModule> = listOf(
        LearningModule(
            id = "cyber_basics",
            titleEn = "Cybersecurity Fundamentals",
            titleHi = "साइबर सुरक्षा के मूल सिद्धांत",
            subtitleEn = "CIA Triad, malware, ransomware, and safe daily digital habits.",
            subtitleHi = "CIA ट्रायड, मैलवेयर, रैनसमवेयर और सुरक्षित डिजिटल आदतें।",
            categoryEn = "Core Topic 1",
            categoryHi = "मुख्य विषय 1",
            durationMin = 8,
            points = 60,
            accentTag = "FOUNDATIONS",
            sections = listOf(
                ModuleSection(
                    headingEn = "What is Cybersecurity?",
                    headingHi = "साइबर सुरक्षा क्या है?",
                    bodyEn = "Cybersecurity protects devices, networks, accounts, and personal data from unauthorized access, theft, or disruption. It rests on the CIA Triad: Confidentiality (keeping secrets private), Integrity (preventing tampering), and Availability (keeping systems accessible).",
                    bodyHi = "साइबर सुरक्षा आपके डिवाइस, नेटवर्क, खातों और निजी डेटा को अनधिकृत पहुंच, चोरी या नुकसान से बचाती है। यह CIA ट्रायड पर आधारित है: गोपनीयता (Confidentiality), अखंडता (Integrity) और उपलब्धता (Availability)।"
                ),
                ModuleSection(
                    headingEn = "Common Threats Students Face",
                    headingHi = "छात्रों के सामने आम खतरे",
                    bodyEn = "Attackers often target people rather than systems. Recognizing threat types is your first line of defence.",
                    bodyHi = "हमलावर अक्सर सिस्टम से ज़्यादा लोगों को निशाना बनाते हैं। खतरों को पहचानना आपकी पहली सुरक्षा है।",
                    bulletPointsEn = listOf(
                        "Malware & Spyware: Hidden software from pirated APKs or shady links.",
                        "Ransomware: Locks your files and demands payment for release.",
                        "Phishing: Fake emails/SMS posing as banks, colleges, or couriers.",
                        "Weak Credentials: Reused passwords leaked from one breached site."
                    ),
                    bulletPointsHi = listOf(
                        "मैलवेयर व स्पाइवेयर: अनधिकृत ऐप या संदिग्ध लिंक से आने वाला छिपा सॉफ्टवेयर।",
                        "रैनसमवेयर: आपकी फाइलें लॉक कर फिरौती मांगता है।",
                        "फिशिंग: बैंक, कॉलेज या कूरियर बनकर फर्जी संदेश भेजना।",
                        "कमजोर पासवर्ड: एक ही पासवर्ड कई वेबसाइट पर दोहराना।"
                    )
                ),
                ModuleSection(
                    headingEn = "Golden Hygiene Checklist",
                    headingHi = "डिजिटल स्वच्छता चेकलिस्ट",
                    bodyEn = "Simple habits prevent over 90% of everyday account takeovers.",
                    bodyHi = "आसान आदतें रोज़मर्रा की अधिकांश हैकिंग रोक सकती हैं।",
                    bulletPointsEn = listOf(
                        "Keep your OS, browser, and apps updated regularly.",
                        "Download apps only from official stores like Google Play.",
                        "Turn on automatic screen lock and device backups.",
                        "Never click shortened urgent links from unknown numbers."
                    ),
                    bulletPointsHi = listOf(
                        "अपना फोन OS, ब्राउज़र और ऐप हमेशा अपडेट रखें।",
                        "ऐप केवल आधिकारिक स्टोर जैसे Google Play से ही डाउनलोड करें।",
                        "स्क्रीन लॉक और नियमित बैकअप चालू रखें।",
                        "अनजान नंबर से आए जल्दीबाज़ी वाले लिंक पर क्लिक न करें।"
                    )
                )
            ),
            keyTakeawayEn = "Cybersecurity is a habit: update software, verify links, use unique passwords, and enable 2FA.",
            keyTakeawayHi = "साइबर सुरक्षा एक आदत है: अपडेट करें, लिंक जांचें, अलग पासवर्ड रखें और 2FA चालू करें।"
        ),
        LearningModule(
            id = "online_communication",
            titleEn = "Online Communication Security",
            titleHi = "ऑनलाइन संचार सुरक्षा",
            subtitleEn = "E2EE, 2FA, social engineering, privacy settings, and public Wi-Fi risks.",
            subtitleHi = "एंड-टू-एंड एन्क्रिप्शन, 2FA, सोशल इंजीनियरिंग, गोपनीयता और पब्लिक Wi-Fi।",
            categoryEn = "Core Topic 2",
            categoryHi = "मुख्य विषय 2",
            durationMin = 10,
            points = 75,
            accentTag = "COMMS",
            sections = listOf(
                ModuleSection(
                    headingEn = "End-to-End Encryption (E2EE)",
                    headingHi = "एंड-टू-एंड एन्क्रिप्शन (E2EE)",
                    bodyEn = "With E2EE, only the sender and intended recipient can read messages. Even the platform server sees scrambled ciphertext. Always check security codes for sensitive group chats.",
                    bodyHi = "E2EE में केवल भेजने वाला और पाने वाला ही संदेश पढ़ सकता है। बीच के सर्वर को केवल एन्क्रिप्टेड डेटा दिखाई देता है।"
                ),
                ModuleSection(
                    headingEn = "Two-Factor Authentication (2FA) & Privacy",
                    headingHi = "टू-फैक्टर ऑथेंटिकेशन (2FA) और प्राइवेसी",
                    bodyEn = "Even if a password leaks, 2FA blocks logins without your second factor (authenticator app, passkey, or hardware key).",
                    bodyHi = "पासवर्ड लीक होने पर भी 2FA आपके दूसरे सुरक्षा कोड के बिना लॉगिन को रोक देता है।",
                    bulletPointsEn = listOf(
                        "Prefer authenticator apps or passkeys over SMS OTPs when available.",
                        "Limit social media visibility of phone number, school, and live location.",
                        "Review active logged-in devices and revoke unfamiliar sessions."
                    ),
                    bulletPointsHi = listOf(
                        "जहां संभव हो SMS OTP के बजाय ऑथेंटिकेटर ऐप या पासकी चुनें।",
                        "सोशल मीडिया पर फोन नंबर, स्कूल और लाइव लोकेशन सीमित रखें।",
                        "लॉग-इन डिवाइस की सूची नियमित जांचें।"
                    )
                ),
                ModuleSection(
                    headingEn = "Public Wi-Fi & Social Engineering",
                    headingHi = "पब्लिक Wi-Fi और सोशल इंजीनियरिंग",
                    bodyEn = "Attackers create fake hotspots ('Free_Airport_WiFi') to intercept unencrypted traffic, or manipulate emotions (fear, urgency, greed) to trick you into disclosing secrets.",
                    bodyHi = "हमलावर फर्जी फ्री Wi-Fi नेटवर्क बनाकर डेटा चुराते हैं, या डर/लालच दिखाकर जानकारी निकलवाते हैं।",
                    bulletPointsEn = listOf(
                        "Avoid banking or UPI logins on open public Wi-Fi.",
                        "Always verify HTTPS padlock and exact domain spelling.",
                        "Pause before obeying any urgent call, DM, or impersonated friend request."
                    ),
                    bulletPointsHi = listOf(
                        "ओपन पब्लिक Wi-Fi पर बैंकिंग या UPI से बचें।",
                        "हमेशा HTTPS और सटीक डोमेन स्पेलिंग जांचें।",
                        "किसी भी अर्जेंट कॉल या दोस्त बनकर आए पैसे मांगने वाले मैसेज की जांच करें।"
                    )
                )
            ),
            keyTakeawayEn = "Protect every conversation with E2EE, strong privacy defaults, 2FA, and healthy skepticism.",
            keyTakeawayHi = "हर बातचीत को E2EE, सही प्राइवेसी सेटिंग्स, 2FA और सतर्कता से सुरक्षित रखें।"
        ),
        LearningModule(
            id = "digital_payments",
            titleEn = "Digital Payment Safety",
            titleHi = "डिजिटल भुगतान सुरक्षा",
            subtitleEn = "UPI safety, QR code scams, OTP fraud, fake screenshots & screen-sharing traps.",
            subtitleHi = "UPI सुरक्षा, QR कोड स्कैम, OTP धोखाधड़ी, फर्जी स्क्रीनशॉट और स्क्रीन-शेयरिंग।",
            categoryEn = "Core Topic 3",
            categoryHi = "मुख्य विषय 3",
            durationMin = 12,
            points = 90,
            accentTag = "UPI SAFETY",
            sections = listOf(
                ModuleSection(
                    headingEn = "The #1 Golden Rule of UPI",
                    headingHi = "UPI का सबसे महत्वपूर्ण नियम",
                    bodyEn = "CRITICAL: Receiving money through UPI generally does NOT require entering your UPI PIN. Entering your PIN authorizes money LEAVING your bank account. Never disclose your UPI PIN or OTP to anyone.",
                    bodyHi = "महत्वपूर्ण चेतावनी: UPI से पैसे प्राप्त करने के लिए सामान्यतः UPI PIN डालने की आवश्यकता नहीं होती। PIN डालने से आपके खाते से पैसे कटते हैं। अपना PIN या OTP कभी किसी को न बताएं।"
                ),
                ModuleSection(
                    headingEn = "Common Payment Fraud Tactics",
                    headingHi = "आम डिजिटल पेमेंट धोखाधड़ी",
                    bodyEn = "Scammers combine urgency with technical confusion to bypass common sense.",
                    bodyHi = "ठग जल्दीबाज़ी और भ्रम पैदा करके पैसे ट्रांसफर करवाते हैं।",
                    bulletPointsEn = listOf(
                        "QR Code Scams: Scanning a QR and entering PIN to 'receive cashback' actually debits your account.",
                        "OTP Fraud: Fake bank/KYC callers asking for the 6-digit code just sent to your phone.",
                        "Fake Payment Screenshots: Edited images pretending a buyer already paid — always verify in your bank app.",
                        "Screen-Sharing Traps: Asking you to install AnyDesk/TeamViewer/RustDesk to view OTPs live."
                    ),
                    bulletPointsHi = listOf(
                        "QR कोड स्कैम: 'कैशबैक पाने' के लिए QR स्कैन कर PIN डालवाने से पैसे कट जाते हैं।",
                        "OTP धोखाधड़ी: बैंक/KYC अधिकारी बनकर SMS में आए OTP मांगना।",
                        "फर्जी स्क्रीनशॉट: नकली भुगतान रसीद दिखाना — हमेशा अपने बैंक ऐप में बैलेंस जांचें।",
                        "स्क्रीन-शेयरिंग ट्रैप: AnyDesk या अन्य ऐप इंस्टॉल करवाकर OTP देखना।"
                    )
                ),
                ModuleSection(
                    headingEn = "Safe Banking Practices",
                    headingHi = "सुरक्षित बैंकिंग आदतें",
                    bodyEn = "Keep daily transaction limits modest, enable SMS/app alerts, check the payee's verified name before entering your PIN, and never approve unexpected collect requests.",
                    bodyHi = "दैनिक लेनदेन सीमा सीमित रखें, SMS अलर्ट चालू रखें, PIN से पहले प्राप्तकर्ता का नाम जांचें और अनजान कलेक्ट रिक्वेस्ट अस्वीकार करें।"
                )
            ),
            keyTakeawayEn = "PIN = Pay Out. Receiving money via UPI never requires your PIN. Always confirm credits inside your own bank app.",
            keyTakeawayHi = "PIN = पैसा भेजना। पैसे लेने के लिए PIN नहीं लगता। भुगतान हमेशा अपने बैंक ऐप में जांचें।"
        ),
        LearningModule(
            id = "helpline_1930",
            titleEn = "Cybercrime Helpline 1930 Guide",
            titleHi = "साइबर क्राइम हेल्पलाइन 1930 गाइड",
            subtitleEn = "India's official financial cyber fraud helpline & cybercrime.gov.in steps.",
            subtitleHi = "भारत की आधिकारिक वित्तीय साइबर धोखाधड़ी हेल्पलाइन और पोर्टल प्रक्रिया।",
            categoryEn = "Core Topic 4",
            categoryHi = "मुख्य विषय 4",
            durationMin = 9,
            points = 80,
            accentTag = "INDIA 1930",
            sections = listOf(
                ModuleSection(
                    headingEn = "What is Helpline 1930?",
                    headingHi = "हेल्पलाइन 1930 क्या है?",
                    bodyEn = "1930 is India's national toll-free helpline number for reporting cyber financial frauds such as UPI scams, unauthorized card debits, OTP theft, and online banking fraud. It connects to the Citizen Financial Cyber Fraud Reporting and Management System operated with state police and banks.",
                    bodyHi = "1930 भारत का राष्ट्रीय टोल-फ्री नंबर है जहां UPI स्कैम, अनधिकृत कार्ड कटौती, OTP धोखाधड़ी और ऑनलाइन बैंकिंग फ्रॉड की तुरंत शिकायत दर्ज की जाती है।"
                ),
                ModuleSection(
                    headingEn = "What to Keep Ready Before Calling",
                    headingHi = "कॉल करने से पहले क्या तैयार रखें",
                    bodyEn = "Prompt reporting improves the chance of freezing stolen funds before scammers withdraw them — though reporting does NOT guarantee recovery of lost money.",
                    bodyHi = "जितनी जल्दी रिपोर्ट करेंगे, ठगी गई राशि फ्रीज़ होने की संभावना उतनी बेहतर होती है — हालांकि रिपोर्टिंग से राशि की वापसी की गारंटी नहीं होती।",
                    bulletPointsEn = listOf(
                        "Bank name and registered mobile number.",
                        "UTR / Transaction reference number, exact amount, date & time.",
                        "Scammer's phone number, UPI ID, or payment link (if visible).",
                        "Screenshots of SMS alerts, emails, and chat logs."
                    ),
                    bulletPointsHi = listOf(
                        "बैंक का नाम और रजिस्टर्ड मोबाइल नंबर।",
                        "UTR / ट्रांज़ैक्शन नंबर, सही राशि, तारीख और समय।",
                        "ठग का फोन नंबर, UPI ID या फर्जी लिंक।",
                        "SMS अलर्ट, ईमेल और चैट के स्क्रीनशॉट।"
                    )
                ),
                ModuleSection(
                    headingEn = "Official Portal & Post-Fraud Steps",
                    headingHi = "आधिकारिक पोर्टल और तुरंत कदम",
                    bodyEn = "Also file a formal complaint at https://cybercrime.gov.in/, contact your bank immediately to block compromised cards/accounts, change passwords on affected services, and never share OTP/PIN/CVV with anyone claiming to 'recover' funds.",
                    bodyHi = "https://cybercrime.gov.in/ पर भी औपचारिक शिकायत दर्ज करें, बैंक से कार्ड/खाता तुरंत ब्लॉक करवाएं, पासवर्ड बदलें और 'पैसे वापस दिलाने' का दावा करने वालों को कभी OTP/PIN न दें।"
                )
            ),
            keyTakeawayEn = "Dial 1930 and file on cybercrime.gov.in immediately after suspected financial fraud. Never pay 'recovery agents'.",
            keyTakeawayHi = "वित्तीय साइबर ठगी के तुरंत बाद 1930 पर कॉल करें और cybercrime.gov.in पर रिपोर्ट दर्ज करें।"
        ),
        LearningModule(
            id = "phishing_defence",
            titleEn = "Phishing & Impersonation Defence",
            titleHi = "फिशिंग और नकली पहचान से बचाव",
            subtitleEn = "Spot fake domains, urgency traps, SMS smishing, and lookalike senders.",
            subtitleHi = "नकली डोमेन, डर पैदा करने वाले SMS और मिलते-जुलते ईमेल पहचानें।",
            categoryEn = "Security Skill",
            categoryHi = "सुरक्षा कौशल",
            durationMin = 7,
            points = 65,
            accentTag = "DEFENCE",
            sections = listOf(
                ModuleSection(
                    headingEn = "Anatomy of a Phishing Message",
                    headingHi = "फिशिंग संदेश के लक्षण",
                    bodyEn = "Look for slight domain misspellings (e.g., paytmm-kyc.example instead of official sites), generic greetings, extreme urgency ('Account blocked in 30 mins!'), and requests to verify passwords or cards.",
                    bodyHi = "डोमेन में मामूली गलती, सामान्य अभिवादन, अत्यधिक जल्दीबाज़ी ('30 मिनट में खाता बंद!') और पासवर्ड/कार्ड मांगना फिशिंग के प्रमुख संकेत हैं।"
                ),
                ModuleSection(
                    headingEn = "Verify Through Official Channels",
                    headingHi = "आधिकारिक माध्यम से पुष्टि करें",
                    bodyEn = "Never click the link inside an unexpected alert. Open the official app directly or type the bank/service URL yourself."
                    ,
                    bodyHi = "अचानक आए अलर्ट के अंदर के लिंक पर क्लिक न करें। आधिकारिक ऐप या वेबसाइट सीधे खोलकर जांचें।"
                )
            ),
            keyTakeawayEn = "Urgency + unknown link + credential request = classic phishing. Always verify independently.",
            keyTakeawayHi = "जल्दीबाज़ी + अनजान लिंक + निजी जानकारी की मांग = फिशिंग। हमेशा अलग से जांचें।"
        ),
        LearningModule(
            id = "crypto_hygiene",
            titleEn = "Passwords & Cryptography Basics",
            titleHi = "पासवर्ड और क्रिप्टोग्राफी की समझ",
            subtitleEn = "Encoding vs Encryption vs Hashing, passphrases, and password managers.",
            subtitleHi = "एन्कोडिंग, एन्क्रिप्शन और हैशिंग में अंतर तथा सुरक्षित पासवर्ड प्रबंधन।",
            categoryEn = "Core Tech",
            categoryHi = "तकनीकी ज्ञान",
            durationMin = 8,
            points = 70,
            accentTag = "CRYPTO",
            sections = listOf(
                ModuleSection(
                    headingEn = "Encoding vs Encryption vs Hashing",
                    headingHi = "एन्कोडिंग बनाम एन्क्रिप्शन बनाम हैशिंग",
                    bodyEn = "Students often mix these three terms up — understanding the difference is essential in computer science:",
                    bodyHi = "इन तीनों के बीच अंतर समझना कंप्यूटर साइंस में बेहद ज़रूरी है:",
                    bulletPointsEn = listOf(
                        "Encoding (e.g., Base64): Converts data for safe transport. Reversible by anyone, ZERO security.",
                        "Encryption (e.g., AES-256, RSA): Scrambles data using a secret key. Reversible only with the key.",
                        "Hashing (e.g., SHA-256): Creates a fixed-length one-way fingerprint. Cannot be reversed."
                    ),
                    bulletPointsHi = listOf(
                        "एन्कोडिंग (जैसे Base64): डेटा ट्रांसफर के लिए रूप बदलना। कोई भी डिकोड कर सकता है, सुरक्षा नहीं।",
                        "एन्क्रिप्शन (जैसे AES-256): गुप्त कुंजी से डेटा छुपाना। सही कुंजी से वापस पढ़ा जा सकता है।",
                        "हैशिंग (जैसे SHA-256): एक-तरफ़ा डिजिटल फिंगरप्रिंट बनाना। इसे वापस नहीं बदला जा सकता।"
                    )
                ),
                ModuleSection(
                    headingEn = "Passphrases & Managers",
                    headingHi = "पासफ़्रेज़ और पासवर्ड मैनेजर",
                    bodyEn = "Use long, unique passphrases for each service and store them in a reputable password manager so you only have to remember one strong master passphrase.",
                    bodyHi = "हर वेबसाइट के लिए अलग और लंबा पासफ़्रेज़ उपयोग करें और सुरक्षित पासवर्ड मैनेजर की मदद लें।"
                )
            ),
            keyTakeawayEn = "Base64 is encoding, AES is encryption, and SHA-256 is one-way hashing.",
            keyTakeawayHi = "Base64 एन्कोडिंग है, AES एन्क्रिप्शन है और SHA-256 एक-तरफ़ा हैशिंग है।"
        )
    )

    val badges: List<AchievementBadge> = listOf(
        AchievementBadge("first_step", "First Shield", "पहली ढाल", "Joined CyberShield AI Academy.", "CyberShield AI में शामिल हुए।", "shield"),
        AchievementBadge("password_guardian", "Password Guardian", "पासवर्ड रक्षक", "Completed the Password Security Lab.", "पासवर्ड सुरक्षा लैब पूरी की।", "lock"),
        AchievementBadge("phish_spotter", "Phish Spotter", "फिशिंग डिटेक्टर", "Completed the Phishing Detection Lab.", "फिशिंग डिटेक्शन लैब पूरी की।", "search"),
        AchievementBadge("upi_defender", "UPI Defender", "UPI रक्षक", "Mastered Digital Payment Safety.", "डिजिटल भुगतान सुरक्षा पूरी की।", "payment"),
        AchievementBadge("helpline_ready", "1930 Ready", "1930 तैयार", "Read India's 1930 Emergency Guide.", "1930 हेल्पलाइन गाइड पढ़ी।", "phone"),
        AchievementBadge("crypto_explorer", "Crypto Explorer", "क्रिप्टो खोजकर्ता", "Explored the Encryption Lab.", "एन्क्रिप्शन लैब का उपयोग किया।", "code"),
        AchievementBadge("quiz_rookie", "Arena Challenger", "क्विज़ चैलेंजर", "Completed a Challenge Arena quiz.", "चैलेंज एरिना क्विज़ पूरी की।", "trophy"),
        AchievementBadge("cyber_scholar", "Cyber Scholar", "साइबर विद्वान", "Scored 80%+ in a quiz or completed 4 modules.", "क्विज़ में 80%+ या 4 मॉड्यूल पूरे किए।", "star"),
    )

    val dailyTips: List<CyberTip> = listOf(
        CyberTip(
            "t1", "UPI Safety", "UPI सुरक्षा",
            "Never enter your UPI PIN to receive money or claim cashback. PIN is strictly for debiting money.",
            "पैसे प्राप्त करने या कैशबैक लेने के लिए कभी UPI PIN न डालें। PIN केवल पैसे भेजने के लिए होता है।"
        ),
        CyberTip(
            "t2", "Passwords", "पासवर्ड",
            "A 14-character passphrase like 'Mango!River_79#Cloud' is far stronger than 'P@ssw0rd1'.",
            "'Mango!River_79#Cloud' जैसा लंबा पासफ़्रेज़ 'P@ssw0rd1' से कहीं अधिक सुरक्षित है।"
        ),
        CyberTip(
            "t3", "1930 Helpline", "1930 हेल्पलाइन",
            "Report suspected financial cyber fraud immediately by calling 1930 or visiting cybercrime.gov.in.",
            "वित्तीय साइबर ठगी होने पर तुरंत 1930 पर कॉल करें या cybercrime.gov.in पर रिपोर्ट दर्ज करें।"
        ),
        CyberTip(
            "t4", "Communication", "ऑनलाइन संचार",
            "Enable Two-Factor Authentication (2FA) using an authenticator app or passkey on email and social accounts.",
            "ईमेल और सोशल मीडिया पर ऑथेंटिकेटर ऐप या पासकी वाला 2FA ज़रूर चालू करें।"
        ),
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            "Does CyberShield AI ever store the password I type in the Password Lab?",
            "क्या पासवर्ड लैब में टाइप किया गया पासवर्ड कहीं सेव होता है?",
            "No. All password strength analysis runs 100% locally in memory on your phone. Nothing is logged, saved, or sent online.",
            "नहीं। पासवर्ड मजबूती की सारी जांच 100% आपके फोन में लोकल होती है। कुछ भी सेव या इंटरनेट पर नहीं भेजा जाता।"
        ),
        FaqItem(
            "Do I need to enter my UPI PIN to receive money?",
            "क्या UPI से पैसे लेने के लिए PIN डालना पड़ता है?",
            "No. Receiving money via UPI generally does NOT require entering your UPI PIN. Only enter your PIN when YOU are paying someone.",
            "नहीं। पैसे प्राप्त करने के लिए सामान्यतः UPI PIN की आवश्यकता नहीं होती। PIN केवल भुगतान करते समय डालें।"
        ),
        FaqItem(
            "Does calling 1930 guarantee my money will be recovered?",
            "क्या 1930 पर कॉल करने से पैसे वापसी की गारंटी होती है?",
            "Prompt reporting increases the chance of freezing fraudulent transactions in the banking system, but it does NOT guarantee recovery of lost funds.",
            "जल्दी शिकायत करने से ठगी की राशि फ्रीज़ होने की संभावना बढ़ती है, परंतु वापसी की गारंटी नहीं होती।"
        ),
        FaqItem(
            "Are Caesar Cipher and Base64 safe for real messaging?",
            "क्या Caesar Cipher और Base64 असली सुरक्षा के लिए सुरक्षित हैं?",
            "No! Both are strictly educational demonstrations. Real apps use modern cryptography such as AES-256-GCM and TLS 1.3.",
            "नहीं! दोनों केवल सीखने के उदाहरण हैं। असली ऐप्स AES-256-GCM और TLS 1.3 जैसी आधुनिक क्रिप्टोग्राफी उपयोग करते हैं।"
        ),
        FaqItem(
            "What is High Thinking Mode in the AI Learning Assistant?",
            "AI सहायक में हाई थिंकिंग मोड क्या है?",
            "High Thinking Mode uses the Gemini 4 Carbon model with high reasoning effort to break down complex cybersecurity, encryption, and fraud-prevention scenarios in deeper detail.",
            "हाई थिंकिंग मोड जटिल साइबर सुरक्षा, एन्क्रिप्शन और फ्रॉड-रोकथाम प्रश्नों को गहराई से समझाने के लिए Gemini 4 Carbon का उपयोग करता है।"
        ),
    )

    val notifications: List<Pair<String, String>> = listOf(
        "UPI Safety Alert" to "Reminder: Never scan a QR code or enter your UPI PIN to receive cashback or refunds.",
        "India Helpline 1930" to "Save 1930 and cybercrime.gov.in in your emergency contacts for quick reporting.",
        "New Lab Available" to "Try the Encryption Demo Lab to compare Base64 encoding, Caesar Cipher, and SHA-256 hashing.",
        "AI High Thinking" to "Toggle High Thinking Mode in the AI tab for step-by-step explanations of tricky cyber scenarios."
    )
}
