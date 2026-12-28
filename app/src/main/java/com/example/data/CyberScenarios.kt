package com.example.data

data class ThreatClue(
    val id: String,
    val labelEn: String,
    val labelHi: String,
)

data class DetailedPhishingScenario(
    val id: String,
    val channel: String, // "Email" or "SMS"
    val sender: String,
    val replyTo: String? = null,
    val timestampLabel: String,
    val subject: String,
    val body: String,
    val suspiciousUrl: String? = null,
    val attachmentName: String? = null,
    val isPhishing: Boolean,
    val correctClueIds: Set<String>,
    val analysisPointsEn: List<String>,
    val analysisPointsHi: List<String>,
    val explanationEn: String,
    val explanationHi: String,
)

object CyberScenarios {
    val threatClues: List<ThreatClue> = listOf(
        ThreatClue("sender", "Suspicious sender / mismatch", "संदिग्ध प्रेषक / मिलान नहीं"),
        ThreatClue("urgency", "Panic / urgent deadline", "डर या तत्काल समय-सीमा"),
        ThreatClue("link", "Fake / HTTP lookalike link", "फर्जी / असुरक्षित लिंक"),
        ThreatClue("secret", "Asks for OTP / PIN / password", "OTP / PIN / पासवर्ड की मांग"),
        ThreatClue("prize", "Too-good-to-be-true prize/fee", "अवास्तविक इनाम या छोटा शुल्क"),
        ThreatClue("attachment", "Risky attachment (.zip/.apk)", "संदिग्ध फाइल (.zip/.apk)"),
    )

    // 8 strictly fictional educational Email & SMS scenarios (no real malicious URLs)
    val detailedPhishingScenarios: List<DetailedPhishingScenario> = listOf(
        DetailedPhishingScenario(
            id = "phish_1",
            channel = "SMS",
            sender = "+91-98XXX-11204",
            timestampLabel = "Today, 10:14 AM",
            subject = "Urgent KYC Suspension Notice",
            body = "Dear Customer, your bank account KYC expires in 2 HOURS. Tap below to avoid permanent block and verify your OTP & PAN immediately.",
            suspiciousUrl = "http://secure-bank-kyc-update.example.invalid/verify",
            isPhishing = true,
            correctClueIds = setOf("sender", "urgency", "link", "secret"),
            analysisPointsEn = listOf(
                "Personal 10-digit mobile number instead of a verified bank header (e.g., AD-BANK).",
                "Extreme panic wording ('2 HOURS', 'permanent block').",
                "Uses insecure HTTP and an unrelated lookalike domain.",
                "Requests sensitive OTP and PAN verification via link."
            ),
            analysisPointsHi = listOf(
                "आधिकारिक बैंक हेडर के बजाय निजी मोबाइल नंबर से भेजा गया संदेश।",
                "'2 घंटे में बंद' जैसा डर पैदा करने वाला संदेश।",
                "असुरक्षित HTTP और नकली डोमेन लिंक।",
                "लिंक पर OTP व PAN मांगना गंभीर खतरा है।"
            ),
            explanationEn = "Classic SMS smishing attack. Banks never suspend KYC through personal-number links or ask for OTPs. Always check inside your official banking app.",
            explanationHi = "यह क्लासिक स्मिशिंग (SMS फिशिंग) हमला है। बैंक कभी निजी नंबर या लिंक पर OTP नहीं मांगते।"
        ),
        DetailedPhishingScenario(
            id = "phish_2",
            channel = "Email",
            sender = "alerts@campus-portal.edu.in",
            replyTo = "alerts@campus-portal.edu.in",
            timestampLabel = "Today, 09:30 AM",
            subject = "Scheduled Library Portal Maintenance",
            body = "Hello Students, our digital library portal will be offline this Sunday from 2:00 AM to 4:00 AM for routine maintenance. No login, payment, or action is required from your side.",
            isPhishing = false,
            correctClueIds = emptySet(),
            analysisPointsEn = listOf(
                "Official .edu.in sender matches Reply-To address.",
                "Calm, informational tone with no panic deadline.",
                "Zero external links, attachments, or credential requests."
            ),
            analysisPointsHi = listOf(
                "आधिकारिक .edu.in ईमेल और Reply-To समान हैं।",
                "शांतिपूर्ण सूचना, कोई डर या जल्दीबाज़ी नहीं।",
                "कोई लिंक, अटैचमेंट या पासवर्ड की मांग नहीं।"
            ),
            explanationEn = "This appears legitimate: matching institutional domain, informational tone, and zero requests for secrets or clicks.",
            explanationHi = "यह सुरक्षित शैक्षिक संदेश प्रतीत होता है — इसमें कोई फिशिंग संकेत नहीं हैं।"
        ),
        DetailedPhishingScenario(
            id = "phish_3",
            channel = "Email",
            sender = "support@paytmm-cashback.example.invalid",
            replyTo = "claim-fast@free-mail-box.example.invalid",
            timestampLabel = "Yesterday, 6:42 PM",
            subject = "You Won ₹5,000 Student Scholarship Cashback!",
            body = "Congratulations! Claim your guaranteed ₹5,000 reward within 30 minutes by clicking below and entering your 4-digit UPI PIN to receive funds.",
            suspiciousUrl = "http://claim-upi-reward.example.invalid/pin",
            isPhishing = true,
            correctClueIds = setOf("sender", "urgency", "link", "secret", "prize"),
            analysisPointsEn = listOf(
                "Misspelled sender ('paytmm') and mismatched Reply-To address.",
                "Guaranteed ₹5,000 reward lure with a 30-minute timer.",
                "Demands UPI PIN to 'receive' cashback — receiving money never requires a PIN!"
            ),
            analysisPointsHi = listOf(
                "गलत स्पेलिंग ('paytmm') और अलग Reply-To ईमेल।",
                "अवास्तविक ₹5,000 इनाम और 30 मिनट का दबाव।",
                "कैशबैक लेने के लिए UPI PIN मांगना स्पष्ट धोखाधड़ी है।"
            ),
            explanationEn = "Combined phishing and UPI fraud! Never click cashback links or enter your UPI PIN to receive money.",
            explanationHi = "यह फिशिंग और UPI धोखाधड़ी का मिश्रण है। पैसे प्राप्त करने के लिए कभी PIN न डालें।"
        ),
        DetailedPhishingScenario(
            id = "phish_4",
            channel = "SMS",
            sender = "VK-INDPST",
            timestampLabel = "Yesterday, 2:18 PM",
            subject = "Parcel Address Incomplete",
            body = "Parcel IND88392 could not be delivered due to missing house number. Pay a small ₹5 redelivery fee with card & CVV within 12 hours or parcel returns.",
            suspiciousUrl = "http://ind-parcel-fee5.example.invalid/pay",
            isPhishing = true,
            correctClueIds = setOf("urgency", "link", "secret", "prize"),
            analysisPointsEn = listOf(
                "₹5 tiny fee lure used to capture your full card number & CVV.",
                "Unofficial HTTP website instead of the courier's real domain.",
                "Creates fake 12-hour return pressure."
            ),
            analysisPointsHi = listOf(
                "₹5 के छोटे शुल्क के बहाने कार्ड नंबर और CVV चुराने की चाल।",
                "कूरियर की आधिकारिक साइट के बजाय फर्जी HTTP लिंक।",
                "12 घंटे की नकली समय-सीमा।"
            ),
            explanationEn = "Tiny fee scams harvest card credentials to authorize much larger unauthorized debits.",
            explanationHi = "छोटे शुल्क वाले SMS से ठग कार्ड की जानकारी चुराकर बड़ी राशि निकाल लेते हैं।"
        ),
        DetailedPhishingScenario(
            id = "phish_5",
            channel = "Email",
            sender = "it-security@college-mail-help.example.invalid",
            replyTo = "helpdesk99@external-drop.example.invalid",
            timestampLabel = "Dec 26, 8:05 PM",
            subject = "Final Warning: Student Email Deletion Tonight",
            body = "Unusual login detected! Open the attached password reset form ZIP and sign in with your current password tonight or your email will be deleted.",
            suspiciousUrl = "http://college-mail-reset.example.invalid/login",
            attachmentName = "Reset_Password_Form.zip",
            isPhishing = true,
            correctClueIds = setOf("sender", "urgency", "link", "secret", "attachment"),
            analysisPointsEn = listOf(
                "External lookalike domain and mismatched Reply-To.",
                "Threatens account deletion 'tonight'.",
                "Includes a risky ZIP attachment pretending to be a reset form."
            ),
            analysisPointsHi = listOf(
                "बाहरी नकली डोमेन और अलग Reply-To पता।",
                "आज रात खाता डिलीट करने की धमकी।",
                "संदिग्ध ZIP अटैचमेंट और पासवर्ड की मांग।"
            ),
            explanationEn = "Real IT teams never email ZIP login forms. Never open unexpected attachments or enter passwords from alert links.",
            explanationHi = "असली IT विभाग कभी ZIP फाइल में पासवर्ड रीसेट नहीं भेजता।"
        ),
        DetailedPhishingScenario(
            id = "phish_6",
            channel = "SMS",
            sender = "AD-UPIBNK",
            timestampLabel = "Dec 26, 5:40 PM",
            subject = "Bank Debit Alert",
            body = "Rs. 180.00 debited from A/c XX4821 on 26-12-26 to METRO RAIL. If not done by you, contact your bank immediately or call 1930.",
            isPhishing = false,
            correctClueIds = emptySet(),
            analysisPointsEn = listOf(
                "Standard sender ID header format and no external URL.",
                "Does not request OTP, PIN, or card details.",
                "Directs users to official bank support or India's 1930 helpline."
            ),
            analysisPointsHi = listOf(
                "मानक बैंक हेडर और कोई संदिग्ध लिंक नहीं।",
                "कोई OTP, PIN या कार्ड विवरण नहीं मांगा गया।",
                "धोखाधड़ी की स्थिति में 1930 पर संपर्क करने की सही सलाह।"
            ),
            explanationEn = "Safe informational alert format: no link traps, no secret requests, and accurate emergency guidance.",
            explanationHi = "यह सामान्य सुरक्षित लेनदेन अलर्ट का सही उदाहरण है।"
        ),
        DetailedPhishingScenario(
            id = "phish_7",
            channel = "SMS",
            sender = "+91-70XXX-90321",
            timestampLabel = "Dec 25, 11:55 AM",
            subject = "Part-Time Job ₹4,000/Day",
            body = "Earn ₹4,000 daily from home liking videos! Install our WorkTask app APK right now. Limited seats — register within 1 hour!",
            suspiciousUrl = "http://fast-task-jobs.example.invalid/worktask.apk",
            attachmentName = "WorkTask_v2.apk",
            isPhishing = true,
            correctClueIds = setOf("sender", "urgency", "link", "prize", "attachment"),
            analysisPointsEn = listOf(
                "Unknown personal mobile sender offering unrealistic daily pay.",
                "Pushes an untrusted sideloaded .apk file outside Google Play.",
                "Uses artificial scarcity ('Limited seats — 1 hour')."
            ),
            analysisPointsHi = listOf(
                "अनजान नंबर से अवास्तविक दैनिक कमाई का झांसा।",
                "Google Play के बाहर से .apk ऐप इंस्टॉल करने को कहना।",
                "'केवल 1 घंटा' जैसा दबाव बनाना।"
            ),
            explanationEn = "Task-scam + malware risk! Sideloaded APKs can steal SMS OTPs and banking apps. Never install apps from SMS links.",
            explanationHi = "यह जॉब स्कैम और मैलवेयर का खतरा है। SMS लिंक से कभी APK इंस्टॉल न करें।"
        ),
        DetailedPhishingScenario(
            id = "phish_8",
            channel = "Email",
            sender = "examcell@university.ac.in",
            replyTo = "examcell@university.ac.in",
            timestampLabel = "Dec 24, 3:10 PM",
            subject = "Final Computer Science Timetable Published",
            body = "Dear Students, the semester practical timetable is now available on the official notice board and inside the university ERP app. Please check with your class teacher for queries.",
            isPhishing = false,
            correctClueIds = emptySet(),
            analysisPointsEn = listOf(
                "Verified .ac.in domain with matching Reply-To header.",
                "No suspicious links, attachments, or fee demands.",
                "Directs you to check official channels independently."
            ),
            analysisPointsHi = listOf(
                "सत्यापित .ac.in डोमेन और समान Reply-To।",
                "कोई संदिग्ध लिंक, फाइल या भुगतान की मांग नहीं।",
                "सीधे आधिकारिक notice board / ERP देखने की सलाह।"
            ),
            explanationEn = "Legitimate academic notice: encourages independent access through known official channels.",
            explanationHi = "यह सुरक्षित आधिकारिक शैक्षणिक सूचना है।"
        )
    )

    val paymentScenarios: List<PaymentScenario> = listOf(
        PaymentScenario(
            id = "pay_1",
            titleEn = "Online Marketplace QR Scam",
            titleHi = "ऑनलाइन सामान बिक्री QR स्कैम",
            situationEn = "You are selling an old bicycle online for ₹3,500. A buyer says: 'I am sending ₹3,500 right now. Scan this QR code and enter your UPI PIN to receive the money.' What should you do?",
            situationHi = "आप ऑनलाइन पुरानी साइकिल ₹3,500 में बेच रहे हैं। खरीदार कहता है: 'यह QR कोड स्कैन करें और पैसे लेने के लिए UPI PIN डालें।' आप क्या करेंगे?",
            choicesEn = listOf(
                "Scan the QR code and enter the UPI PIN to accept funds",
                "Refuse! Share only your UPI ID if appropriate — receiving money never requires a PIN",
                "Send ₹1 first to test if the QR code works"
            ),
            choicesHi = listOf(
                "QR स्कैन करके पैसे लेने के लिए UPI PIN डाल देंगे",
                "मना करेंगे! पैसे प्राप्त करने के लिए कभी PIN नहीं डालना होता",
                "पहले ₹1 भेजकर टेस्ट करेंगे"
            ),
            safeChoiceIndex = 1,
            explanationEn = "Scanning a QR code and entering your UPI PIN ALWAYS sends money out of your bank account. Never enter your PIN to receive funds.",
            explanationHi = "QR स्कैन कर PIN डालने से हमेशा आपके खाते से पैसे कटते हैं। पैसे प्राप्त करने के लिए PIN नहीं लगता।"
        ),
        PaymentScenario(
            id = "pay_2",
            titleEn = "Fake Payment Screenshot at Shop",
            titleHi = "दुकान पर फर्जी पेमेंट स्क्रीनशॉट",
            situationEn = "A customer shows a green '₹2,400 Paid Successfully' screenshot on their phone and rushes out claiming they have a train to catch. Your UPI app shows no notification yet.",
            situationHi = "एक ग्राहक फोन पर हरा '₹2,400 Paid Successfully' स्क्रीनशॉट दिखाता है और जल्दी में जाने लगता है। आपके ऐप में कोई नोटिफिकेशन नहीं आया है।",
            choicesEn = listOf(
                "Accept the screenshot because it shows a green checkmark",
                "Ask the customer to politely wait until the credit appears inside your own bank/UPI app",
                "Send them your UPI PIN so they can retry faster"
            ),
            choicesHi = listOf(
                "हरा टिक देखकर स्क्रीनशॉट मान लेंगे",
                "अपने बैंक/UPI ऐप में राशि दिखने तक रुकने का अनुरोध करेंगे",
                "दोबारा पेमेंट के लिए अपना PIN बता देंगे"
            ),
            safeChoiceIndex = 1,
            explanationEn = "Screenshots can be faked with editing apps or spoofed demo apps. Always verify payment confirmation directly in your own bank app or SMS alert.",
            explanationHi = "स्क्रीनशॉट आसानी से नकली बनाए जा सकते हैं। हमेशा अपने बैंक ऐप या आधिकारिक SMS से भुगतान की पुष्टि करें।"
        ),
        PaymentScenario(
            id = "pay_3",
            titleEn = "Screen-Sharing Customer Care Trap",
            titleHi = "स्क्रीन-शेयरिंग कस्टमर केयर ट्रैप",
            situationEn = "You searched a helpline number online and the caller asks you to install a remote screen-sharing app (like AnyDesk) to 'process your ₹950 refund'.",
            situationHi = "ऑनलाइन मिले कस्टमर केयर नंबर से कॉल करने वाला '₹950 रिफंड' के लिए AnyDesk जैसा स्क्रीन-शेयरिंग ऐप इंस्टॉल करने को कहता है।",
            choicesEn = listOf(
                "Install it temporarily and read out the 9-digit connection code",
                "Disconnect immediately — genuine banks never ask for screen sharing or OTPs",
                "Share only half of your bank password"
            ),
            choicesHi = listOf(
                "थोड़ी देर के लिए ऐप इंस्टॉल करके कोड बता देंगे",
                "तुरंत कॉल काट देंगे — असली बैंक कभी स्क्रीन-शेयरिंग या OTP नहीं मांगते",
                "केवल आधा पासवर्ड साझा करेंगे"
            ),
            safeChoiceIndex = 1,
            explanationEn = "Screen-sharing apps let scammers watch your screen live, steal SMS OTPs, and drain bank accounts. Always get support numbers only from official apps/websites.",
            explanationHi = "स्क्रीन-शेयरिंग ऐप से ठग आपकी स्क्रीन और OTP लाइव देखकर खाता खाली कर सकते हैं।"
        ),
        PaymentScenario(
            id = "pay_4",
            titleEn = "Unexpected Collect Request",
            titleHi = "अनजान UPI कलेक्ट रिक्वेस्ट",
            situationEn = "You receive a sudden ₹4,999 UPI collect notification reading 'Refund Approved — Click Pay to Credit'. You don't recognize the handle.",
            situationHi = "आपके फोन पर ₹4,999 की अनजान कलेक्ट रिक्वेस्ट आती है जिस पर लिखा है 'रिफंड मंजूर — क्रेडिट के लिए Pay दबाएं'।",
            choicesEn = listOf(
                "Tap Pay and enter PIN quickly before it expires",
                "Decline/report the request — collect requests pull money OUT, not in",
                "Forward the notification link to friends"
            ),
            choicesHi = listOf(
                "एक्सपायर होने से पहले Pay और PIN डाल देंगे",
                "रिक्वेस्ट को अस्वीकार/रिपोर्ट करेंगे — कलेक्ट रिक्वेस्ट से पैसे कटते हैं",
                "लिंक दोस्तों को भेज देंगे"
            ),
            safeChoiceIndex = 1,
            explanationEn = "Fraudsters disguise debit collect requests with misleading messages like 'Refund Approved'. Always decline unknown requests.",
            explanationHi = "ठग 'रिफंड मंजूर' लिखकर पैसे निकालने की रिक्वेस्ट भेजते हैं। अनजान रिक्वेस्ट तुरंत अस्वीकार करें।"
        ),
        PaymentScenario(
            id = "pay_5",
            titleEn = "Unauthorized Debit Response",
            titleHi = "अनधिकृत कटौती के बाद सही कदम",
            situationEn = "You accidentally shared an OTP on a fake call and ₹8,000 was debited from your account. What is your best immediate action?",
            situationHi = "गलती से फर्जी कॉल पर OTP साझा करने के बाद आपके खाते से ₹8,000 कट गए हैं। तुरंत सबसे सही कदम क्या होगा?",
            choicesEn = listOf(
                "Search social media for a private 'cyber recovery agent' asking for a fee",
                "Immediately call 1930, file on cybercrime.gov.in, notify your bank to block access, and save transaction screenshots",
                "Wait a week hoping the scammer refunds the money"
            ),
            choicesHi = listOf(
                "सोशल मीडिया पर पैसे लेकर रिकवरी करने वाले एजेंट को खोजेंगे",
                "तुरंत 1930 पर कॉल करें, cybercrime.gov.in पर रिपोर्ट करें, बैंक को सूचित करें और स्क्रीनशॉट सेव करें",
                "एक हफ्ते इंतजार करेंगे"
            ),
            safeChoiceIndex = 1,
            explanationEn = "Fast reporting on 1930 and cybercrime.gov.in gives banks the best window to freeze stolen funds (though recovery is not guaranteed). Never pay recovery agents.",
            explanationHi = "1930 और cybercrime.gov.in पर तुरंत रिपोर्ट करने से पैसे फ्रीज़ होने की संभावना सबसे अधिक होती है (पर वापसी की गारंटी नहीं है)।"
        )
    )
}
