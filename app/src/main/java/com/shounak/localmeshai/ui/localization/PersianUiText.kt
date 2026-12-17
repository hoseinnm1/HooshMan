package com.shounak.localmeshai.ui.localization

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.AnnotatedString

/**
 * Central Persian UI dictionary for the Persian-first HooshMan screens.
 * Unknown strings and technical model identifiers are intentionally preserved.
 */
object PersianUiText {
    private val exact = mapOf(
        "HooshMan" to "هوش من",
        "HooshMan · Offline-First AI" to "هوش من · هوش مصنوعی آفلاین‌محور",
        "Settings" to "تنظیمات",
        "Search settings, models, memory..." to "جست‌وجو در تنظیمات، مدل‌ها و حافظه...",
        "Copy" to "کپی",
        "Close" to "بستن",
        "Done" to "انجام شد",
        "Cancel" to "لغو",
        "Apply" to "اعمال",
        "Auto" to "خودکار",
        "Think" to "تفکر",
        "Edit prompt" to "ویرایش دستور",
        "Clear" to "پاک‌کردن",
        "Seed" to "بذر",
        "Generation Seed" to "بذر تولید",
        "Auto (random)" to "خودکار (تصادفی)",
        "Type your prompt…" to "دستور خود را بنویسید…",
        "Edits are saved to the chatbox draft." to "تغییرات در پیش‌نویس کادر گفت‌وگو ذخیره می‌شوند.",
        "Find in chat" to "جست‌وجو در گفت‌وگو",
        "Chat details" to "جزئیات گفت‌وگو",
        "Share link" to "اشتراک‌گذاری پیوند",
        "Compact chat" to "فشرده‌سازی گفت‌وگو",
        "Delete chat" to "حذف گفت‌وگو",
        "Find in chat..." to "جست‌وجو در گفت‌وگو...",
        "No results found" to "نتیجه‌ای پیدا نشد",
        "Add / Browse Models" to "افزودن / مرور مدل‌ها",
        "Download or import local models" to "دانلود یا واردکردن مدل‌های محلی",
        "No models available" to "مدلی در دسترس نیست",
        "Checking model…" to "در حال بررسی مدل…",
        "Try Anyway" to "با این حال امتحان کن",
        "Model Needs Attention" to "مدل نیاز به بررسی دارد",
        "Stopped before an answer was generated" to "پیش از تولید پاسخ متوقف شد",
        "RECENT CHATS" to "گفت‌وگوهای اخیر",
        "Search conversations..." to "جست‌وجو در گفت‌وگوها...",
        "Input" to "ورودی",
        "Raw tool result" to "نتیجهٔ خام ابزار",
        "This will permanently delete all chat sessions and their uploaded media. This cannot be undone." to "همهٔ گفت‌وگوها و رسانه‌های بارگذاری‌شده برای همیشه حذف می‌شوند. این کار قابل بازگشت نیست.",
        "From knowledge base, for the next message" to "استفاده از پایگاه دانش برای پیام بعدی",
        "Indexing document into RAG Knowledge Base..." to "در حال نمایه‌سازی سند در پایگاه دانش RAG...",
        "Converting audio file to 16kHz WAV..." to "در حال تبدیل فایل صوتی به WAV با نرخ ۱۶ کیلوهرتز...",
        "Offline Audio" to "صدای آفلاین",
        "RAG Document Knowledge Base" to "پایگاه دانش اسناد (RAG)",
        "Leave empty for a random seed on each generation, or enter a fixed number to reproduce results." to "برای انتخاب بذر تصادفی در هر بار تولید خالی بگذارید؛ یا برای تکرارپذیری نتیجه یک عدد ثابت وارد کنید.",
        "Private, local intelligence running directly on your phone hardware. Everything on this device works without an account." to "هوش مصنوعی خصوصی و محلی که مستقیماً روی سخت‌افزار گوشی اجرا می‌شود. قابلیت‌های محلی به حساب کاربری نیاز ندارند.",
        "Select the active persona to guide model responses, tone, and system instructions across all chats." to "شخصیت فعال را برای تعیین لحن، پاسخ‌ها و دستورهای سیستمی همهٔ گفت‌وگوها انتخاب کنید.",
        "You can also define custom persistent instructions and context limits for each individual model in Model Profiles." to "همچنین می‌توانید برای هر مدل در بخش پروفایل مدل‌ها، دستورهای پایدار و محدودیت متن زمینه تعریف کنید.",
        "Configure Model Profiles" to "تنظیم پروفایل مدل‌ها",
        "Manage Saved Memories" to "مدیریت حافظه‌های ذخیره‌شده",
        "Manage tool skills" to "مدیریت مهارت‌های ابزارها",
        "Workflows" to "گردش‌کارها",
        "UPCOMING" to "به‌زودی",
        "Chain models, prompts, documents, and tools into automated multi-step pipelines." to "مدل‌ها، دستورها، اسناد و ابزارها را در گردش‌کارهای چندمرحله‌ای خودکار به هم متصل کنید.",
        "What's in Development:" to "موارد در حال توسعه:",
        "Suggest a Workflow / Automation" to "پیشنهاد گردش‌کار / خودکارسازی",
        "Knowledge Base Status" to "وضعیت پایگاه دانش",
        "Manage Knowledge Base" to "مدیریت پایگاه دانش",
        "Clear RAG Knowledge Base" to "پاک‌کردن پایگاه دانش RAG",
        "Download" to "دانلود",
        "Delete" to "حذف",
        "Auto selects the fastest crash-safe accelerator (NPU → Vulkan GPU → ARM CPU). Changing this automatically re-initializes the active model." to "سریع‌ترین شتاب‌دهندهٔ پایدار را به‌صورت خودکار انتخاب می‌کند (NPU ← GPU وولکان ← CPU آرم). تغییر این گزینه مدل فعال را دوباره راه‌اندازی می‌کند.",
        "Hugging Face Read Token" to "توکن خواندن Hugging Face",
        "How to create token" to "روش ساخت توکن",
        "Save Token" to "ذخیرهٔ توکن",
        "Local-First Model Processing" to "پردازش مدل روی دستگاه",
        "When a local model is selected, text generation, vision inference, memory queries, and document embeddings run on your phone. Web search, periodic update checks, model downloads, and configured remote MCP/API services may use the network." to "با انتخاب مدل محلی، تولید متن، تحلیل تصویر، جست‌وجوی حافظه و بردارسازی اسناد روی گوشی انجام می‌شود. جست‌وجوی وب، بررسی دوره‌ای به‌روزرسانی، دانلود مدل و سرویس‌های راه‌دور MCP/API ممکن است از اینترنت استفاده کنند.",
        "Private App Storage" to "ذخیره‌سازی خصوصی برنامه",
        "Conversations, attachments, memories, and settings are stored in the app’s private Android storage. Exported backups or data sent to configured remote services are outside that private storage." to "گفت‌وگوها، پیوست‌ها، حافظه‌ها و تنظیمات در فضای خصوصی برنامه در اندروید نگهداری می‌شوند. نسخه‌های پشتیبان صادرشده یا داده‌های ارسالی به سرویس‌های راه‌دور خارج از این فضای خصوصی هستند.",
        "Offline-First Operation" to "کارکرد آفلاین‌محور",
        "HooshMan can run local models without an internet connection after the required models are downloaded. Optional network features still require connectivity." to "پس از دانلود مدل‌های لازم، هوش من می‌تواند مدل‌های محلی را بدون اینترنت اجرا کند. قابلیت‌های اختیاری شبکه همچنان به اتصال نیاز دارند.",
        "Send Latest Crash to Repo" to "ارسال آخرین گزارش خطا به مخزن",
        "Report Bug / Issue to Repo" to "گزارش اشکال به مخزن",
        "Private AI on your phone." to "هوش مصنوعی خصوصی روی گوشی شما.",
        "Version" to "نسخه",
        "Build" to "ساخت",
        "CONTACT" to "تماس",
        "UPDATES" to "به‌روزرسانی‌ها",
        "Checking for updates…" to "در حال بررسی به‌روزرسانی…",
        "Check for Updates Now" to "اکنون بررسی به‌روزرسانی",
        "Dismiss" to "رد کردن",
        "No crash reports available." to "گزارش خطایی در دسترس نیست.",
        "Select report:" to "انتخاب گزارش:",
        "Send to Repo" to "ارسال به مخزن",
        "Save / Share Full Crash Log (.txt)" to "ذخیره / اشتراک گزارش کامل خطا (.txt)",
        "Clear All Crash Reports" to "پاک‌کردن همهٔ گزارش‌های خطا",
        "Open Online" to "بازکردن آنلاین",
        "Text models" to "مدل‌های متنی",
        "Add model" to "افزودن مدل",
        "Search models" to "جست‌وجوی مدل‌ها",
        "Model Manager" to "مدیریت مدل‌ها",
        "No models match your filter" to "هیچ مدلی با این فیلتر مطابقت ندارد",
        "Clear filter" to "پاک‌کردن فیلتر",
        "Private offline inference" to "استنتاج خصوصی و آفلاین",
        "Downloads use the network once. Chat and image questions run from local files." to "دانلودها فقط هنگام دریافت به اینترنت نیاز دارند. گفت‌وگو و پرسش‌های تصویری از فایل‌های محلی اجرا می‌شوند.",
        "Access" to "دسترسی",
        "Hugging Face read token" to "توکن خواندن Hugging Face",
        "Save" to "ذخیره",
        "Rename Model" to "تغییر نام مدل",
        "Choose any display name (1–120 characters). Applies across Model Manager, Chat, Telemetry, and Settings." to "یک نام نمایشی دلخواه (۱ تا ۱۲۰ نویسه) انتخاب کنید. این نام در مدیریت مدل‌ها، گفت‌وگو، گزارش‌ها و تنظیمات نمایش داده می‌شود.",
        "Model name" to "نام مدل",
        "Reset" to "بازنشانی",
        "Optional 512×512 HD Add-on (+2.30 GiB)" to "افزونهٔ اختیاری کیفیت HD با وضوح ۵۱۲×۵۱۲ (+۲٫۳۰ گیگابایت)",
        "On 8 GB devices (~5.0 GiB peak RAM), 512×512 runs slowly; 256×256 is recommended." to "روی دستگاه‌های ۸ گیگابایتی با مصرف اوج حدود ۵ گیگابایت RAM، وضوح ۵۱۲×۵۱۲ کند است؛ وضوح ۲۵۶×۲۵۶ پیشنهاد می‌شود.",
        "Remove 512×512 HD" to "حذف وضوح HD ۵۱۲×۵۱۲",
        "Download 512×512 HD" to "دانلود وضوح HD ۵۱۲×۵۱۲",
        "Removing…" to "در حال حذف…",
        "Relink files" to "پیوند دوبارهٔ فایل‌ها",
        "Runs one cold and three warm tasks with synthetic inputs. Measures completion latency, not output quality." to "یک اجرای سرد و سه اجرای گرم با ورودی ساختگی انجام می‌دهد. زمان پاسخ را می‌سنجد، نه کیفیت خروجی را.",
        "Runs 5 cold samples and 20 warm samples across CPU and Vulkan to verify if Vulkan improves latency by >= 10% without frame stalls or regressions." to "۵ نمونهٔ سرد و ۲۰ نمونهٔ گرم را روی CPU و وولکان اجرا می‌کند تا بهبود حداقل ۱۰ درصدی تأخیر بدون مکث تصویر یا پسرفت بررسی شود.",
        "Runs cold load and warm prompt evaluations to measure Time to First Token (TTFT), sustained decode throughput (t/s), and UI frame smoothness." to "بارگذاری سرد و ارزیابی گرم را برای سنجش زمان اولین توکن (TTFT)، سرعت پایدار تولید توکن و روانی رابط کاربری اجرا می‌کند.",
        "Re-test" to "آزمایش دوباره",
        "Run Check" to "اجرای بررسی",
        "Bench" to "آزمون عملکرد",
        "GGUF Native Diagnostics" to "عیب‌یابی بومی GGUF",
        "No diagnostic output was recorded." to "هیچ خروجی عیب‌یابی ثبت نشده است.",
        "Copy Report" to "کپی گزارش",
        "Diag" to "عیب‌یابی",
        "Page" to "صفحه",
        "Cancelling…" to "در حال لغو…",
        "Cancel download" to "لغو دانلود",
        "Token Required" to "توکن لازم است",
        "Hugging Face Access Token needed" to "توکن دسترسی Hugging Face لازم است",
        "Please open Settings → Providers & API to enter your Hugging Face read token." to "برای واردکردن توکن خواندن Hugging Face، تنظیمات ← ارائه‌دهندگان و API را باز کنید.",
        "Open Settings" to "بازکردن تنظیمات",
        "About HooshMan" to "دربارهٔ هوش من",
        "What's new" to "تغییرات",
        "Licenses" to "مجوزها",
        "Website" to "وب‌سایت",
        "Source code" to "کد منبع",
        "Contact support" to "تماس با پشتیبانی",
        "Copy support link" to "کپی پیوند پشتیبانی",
        "Privacy policy" to "سیاست حریم خصوصی",
        "Terms of use" to "شرایط استفاده",
        "Privacy & Architecture" to "حریم خصوصی و معماری",
        "Offline-first local processing and optional network access" to "پردازش محلی و آفلاین‌محور همراه با دسترسی اختیاری به شبکه",
        "Offline-first; local processing by default; optional network features" to "آفلاین‌محور؛ پردازش محلی به‌صورت پیش‌فرض و قابلیت‌های اختیاری شبکه",
        "Open the official HooshMan GitHub repository" to "بازکردن مخزن رسمی هوش من در گیت‌هاب",
        "Browse the HooshMan source code on GitHub" to "مشاهدهٔ کد منبع هوش من در گیت‌هاب",
        "Open the HooshMan issue tracker" to "بازکردن بخش گزارش مسئلهٔ هوش من",
        "Copy the repository issue-tracker address" to "کپی نشانی گزارش مسئله در مخزن",
        "Support link copied to clipboard!" to "پیوند پشتیبانی کپی شد!",
        "Could not open the HooshMan issue tracker." to "بازکردن بخش گزارش مسئلهٔ هوش من ممکن نشد.",
        "Open Source Licenses" to "مجوزهای متن‌باز",
        "Privacy Policy" to "سیاست حریم خصوصی",
        "Terms of Use" to "شرایط استفاده",
        "What's new in HooshMan" to "تغییرات هوش من",
        "Offline-First AI Architecture" to "معماری هوش مصنوعی آفلاین‌محور",
        "Local-First Model Processing" to "پردازش مدل روی دستگاه",
        "Private App Storage" to "ذخیره‌سازی خصوصی برنامه",
        "Offline-First Operation" to "کارکرد آفلاین‌محور",
        "Appearance" to "ظاهر برنامه",
        "General" to "عمومی",
        "Chat defaults" to "تنظیمات پیش‌فرض گفت‌وگو",
        "Voice & Speech" to "صدا و گفتار",
        "Memory" to "حافظه",
        "Providers & API" to "ارائه‌دهندگان و API",
        "Agent & Tools" to "عامل هوشمند و ابزارها",
        "Local API & MCP" to "API محلی و MCP",
        "Storage" to "ذخیره‌سازی",
        "Backup" to "پشتیبان‌گیری",
        "Troubleshooting" to "عیب‌یابی",
        "Diagnostics & Crash Reports" to "عیب‌یابی و گزارش خطا"
    )

    fun translate(text: String, language: String): String {
        if (!language.startsWith("fa", ignoreCase = true)) return text
        exact[text]?.let { return it }
        return translateDynamic(text) ?: text
    }

    private fun translateDynamic(text: String): String? {
        Regex("^No settings matching \"(.+)\"$").matchEntire(text)?.let {
            return "تنظیماتی با عبارت «${it.groupValues[1]}» پیدا نشد"
        }
        Regex("^(\\d+) result\\(s\\) found$").matchEntire(text)?.let {
            return "${it.groupValues[1]} نتیجه پیدا شد"
        }
        Regex("^Saved Memories \\((\\d+)\\)$").matchEntire(text)?.let {
            return "حافظه‌های ذخیره‌شده (${it.groupValues[1]})"
        }
        Regex("^(\\d+) active$").matchEntire(text)?.let {
            return "${it.groupValues[1]} فعال"
        }
        Regex("^Top-K Chunks: (\\d+) \\| Min Relevance: (\\d+)%$").matchEntire(text)?.let {
            return "تعداد بخش‌های برتر: ${it.groupValues[1]} | حداقل ارتباط: ${it.groupValues[2]}٪"
        }
        Regex("^Downloading (.+)… (\\d+)% of (.+)$").matchEntire(text)?.let {
            return "در حال دریافت ${it.groupValues[1]}… ${it.groupValues[2]}٪ از ${it.groupValues[3]}"
        }
        Regex("^Re-indexing documents… (\\d+)/(\\d+) chunks$").matchEntire(text)?.let {
            return "نمایه‌سازی دوبارهٔ اسناد… ${it.groupValues[1]} از ${it.groupValues[2]} بخش"
        }
        Regex("^Detected Hardware: (.+)$").matchEntire(text)?.let {
            return "سخت‌افزار شناسایی‌شده: ${it.groupValues[1]}"
        }
        Regex("^NPU unavailable: (.+)$").matchEntire(text)?.let {
            return "NPU در دسترس نیست: ${it.groupValues[1]}"
        }
        Regex("^Note for selected model: (.+)$").matchEntire(text)?.let {
            return "نکتهٔ مدل انتخاب‌شده: ${it.groupValues[1]}"
        }
        Regex("^View Saved Crash Reports \\((\\d+)\\)$").matchEntire(text)?.let {
            return "مشاهدهٔ گزارش‌های خطای ذخیره‌شده (${it.groupValues[1]})"
        }
        Regex("^Update Available: v(.+)$").matchEntire(text)?.let {
            return "نسخهٔ جدید موجود است: ${it.groupValues[1]}"
        }
        Regex("^✓ HooshMan is up to date \\((.+)\\)$").matchEntire(text)?.let {
            return "✓ هوش من به‌روز است (${it.groupValues[1]})"
        }
        Regex("^Update check failed: (.+)$").matchEntire(text)?.let {
            return "بررسی به‌روزرسانی ناموفق بود: ${it.groupValues[1]}"
        }
        Regex("^Crash Reports \\((\\d+)\\)$").matchEntire(text)?.let {
            return "گزارش‌های خطا (${it.groupValues[1]})"
        }
        Regex("^#(\\d+) • (.+)$").matchEntire(text)?.let {
            return "#${it.groupValues[1]} • ${it.groupValues[2]}"
        }
        Regex("^How to fix: (.+)$").matchEntire(text)?.let {
            return "روش رفع: ${it.groupValues[1]}"
        }
        Regex("^KB: (.+)$").matchEntire(text)?.let {
            return "پایگاه دانش: ${it.groupValues[1]}"
        }
        Regex("^(\\d+) chars$").matchEntire(text)?.let {
            return "${it.groupValues[1]} نویسه"
        }
        Regex("^(\\d+)T CPU$").matchEntire(text)?.let {
            return "${it.groupValues[1]} رشتهٔ پردازشی CPU"
        }
        Regex("^(\\d+)/(\\d+) tok$").matchEntire(text)?.let {
            return "${it.groupValues[1]} از ${it.groupValues[2]} توکن"
        }
        Regex("^📚 Sourced from (.+)$").matchEntire(text)?.let {
            return "📚 برگرفته از ${it.groupValues[1]}"
        }
        Regex("^Tip: (.+)$").matchEntire(text)?.let {
            return "نکته: ${it.groupValues[1]}"
        }
        Regex("^Used (.+)$").matchEntire(text)?.let {
            return "استفاده‌شده: ${it.groupValues[1]}"
        }
        Regex("^⚡ (.+)/s$").matchEntire(text)?.let {
            return "⚡ ${it.groupValues[1]} در ثانیه"
        }
        Regex("^⏱️ ETA: (.+)$").matchEntire(text)?.let {
            return "⏱️ زمان باقی‌مانده: ${it.groupValues[1]}"
        }
        Regex("^💡 (.+)$").matchEntire(text)?.let {
            return "💡 ${it.groupValues[1]}"
        }
        Regex("^❌ Benchmark Error: (.+)$").matchEntire(text)?.let {
            return "❌ خطای آزمون عملکرد: ${it.groupValues[1]}"
        }
        Regex("^• Warm task latency: (.+) ms$").matchEntire(text)?.let {
            return "• تأخیر اجرای گرم: ${it.groupValues[1]} میلی‌ثانیه"
        }
        Regex("^• Cold load \\+ task: (.+) ms$").matchEntire(text)?.let {
            return "• بارگذاری سرد + اجرا: ${it.groupValues[1]} میلی‌ثانیه"
        }
        Regex("^• Warm TTFT: CPU (.+) ms vs GPU (.+) ms \\((.+)\\)$").matchEntire(text)?.let {
            return "• زمان اولین توکن در اجرای گرم: CPU ${it.groupValues[1]} و GPU ${it.groupValues[2]} میلی‌ثانیه (${it.groupValues[3]})"
        }
        Regex("^• Cold Load \\+ First Token: CPU (.+) ms vs GPU (.+) ms$").matchEntire(text)?.let {
            return "• بارگذاری سرد + اولین توکن: CPU ${it.groupValues[1]} و GPU ${it.groupValues[2]} میلی‌ثانیه"
        }
        Regex("^• Warm TTFT: (.+) ms$").matchEntire(text)?.let {
            return "• زمان اولین توکن در اجرای گرم: ${it.groupValues[1]} میلی‌ثانیه"
        }
        Regex("^• Cold Load \\+ First Token: (.+) ms$").matchEntire(text)?.let {
            return "• بارگذاری سرد + اولین توکن: ${it.groupValues[1]} میلی‌ثانیه"
        }
        Regex("^• Max UI Render Stall: (.+) ms$").matchEntire(text)?.let {
            return "• بیشترین مکث نمایش رابط کاربری: ${it.groupValues[1]} میلی‌ثانیه"
        }
        Regex("^Status: (.+)\\nContext: (.+) tokens$").matchEntire(text)?.let {
            return "وضعیت: ${it.groupValues[1]}\\nمتن زمینه: ${it.groupValues[2]} توکن"
        }
        Regex("^❌ Diagnostic Error: (.+)$").matchEntire(text)?.let {
            return "❌ خطای عیب‌یابی: ${it.groupValues[1]}"
        }
        Regex("^(.+) requires a Hugging Face Access Token to download\\.$").matchEntire(text)?.let {
            return "برای دانلود ${it.groupValues[1]} به توکن دسترسی Hugging Face نیاز است."
        }
        Regex("^Nothing found for (.+)\\. Try clearing the filter to see all models\\.$").matchEntire(text)?.let {
            return "برای ${it.groupValues[1]} موردی پیدا نشد. برای دیدن همهٔ مدل‌ها فیلتر را پاک کنید."
        }
        return null
    }
}

@Composable
fun localizedUiText(text: String): String {
    val language = LocalConfiguration.current.locales[0].language
    return PersianUiText.translate(text, language)
}

fun localizedUiText(text: AnnotatedString): AnnotatedString = text
