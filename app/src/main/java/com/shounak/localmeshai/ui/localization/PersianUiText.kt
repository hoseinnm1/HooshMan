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
        "Auto selects the fastest crash-safe accelerator (NPU → Vulkan GPU → ARM CPU). Changing this automatically re-initializes the active model." to "سریع‌ترین شتاب‌دهندهٔ پایدار را به‌صورت خودکار انتخاب می‌کند (NPU → GPU وولکان → CPU آرم). تغییر این گزینه مدل فعال را دوباره راه‌اندازی می‌کند.",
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
        "Add Model" to "افزودن مدل",
        "Select model weights along with configuration, tokenizer, or processor files. Multi-folder pipelines can be imported as .zip or .solusmodel archives." to "وزن‌های مدل را همراه با فایل‌های پیکربندی، توکن‌ساز یا پردازشگر انتخاب کنید. بسته‌های چندپوشه‌ای را می‌توان به‌صورت .zip یا آرشیو قدیمی .solusmodel وارد کرد.",
        "Inspected Model Ready" to "مدل بررسی شد و آماده است",
        "Artifacts:" to "فایل‌های مدل:",
        "Registering..." to "در حال ثبت...",
        "Register Model" to "ثبت مدل",
        "Cancel repository downloads" to "لغو دانلودهای مخزن",
        "Browse and download models directly from Hugging Face repositories. Required companions and shards are resolved automatically." to "مدل‌ها را مستقیماً از مخزن‌های Hugging Face مرور و دانلود کنید. فایل‌های همراه و بخش‌های لازم به‌صورت خودکار شناسایی می‌شوند.",
        "Repository or model URL" to "نشانی مخزن یا مدل",
        "Listing repository files..." to "در حال فهرست‌کردن فایل‌های مخزن...",
        "Resolution Notice" to "اطلاعیهٔ شناسایی وابستگی‌ها",
        "Open Settings for HF Token" to "برای واردکردن توکن HF تنظیمات را باز کنید",
        "Select files to download. Shards and required companions are included automatically." to "فایل‌های موردنظر برای دانلود را انتخاب کنید. بخش‌ها و فایل‌های همراه لازم به‌صورت خودکار افزوده می‌شوند.",
        "Filter files" to "فیلتر فایل‌ها",
        "Select all files" to "انتخاب همهٔ فایل‌ها",
        "Clear selection" to "لغو انتخاب‌ها",
        "Open" to "بازکردن",
        "No files match this filter." to "هیچ فایلی با این فیلتر مطابقت ندارد.",
        "Save files only (no model import)" to "فقط ذخیرهٔ فایل‌ها (بدون واردکردن مدل)",
        "Direct Model Download" to "دانلود مستقیم مدل",
        "Direct HTTP model URLs: .gguf, .task, .litertlm, .onnx, .tflite, .safetensors. Portable models also require config.json and tokenizer.json at the same URL folder." to "نشانی مستقیم HTTP برای مدل‌های .gguf، .task، .litertlm، .onnx، .tflite و .safetensors پشتیبانی می‌شود. مدل‌های قابل‌حمل به config.json و tokenizer.json در همان پوشهٔ نشانی نیز نیاز دارند.",
        "Model Name (optional)" to "نام مدل (اختیاری)",
        "Text (LLM)" to "متنی (LLM)",
        "Vision / Multimodal" to "بینایی / چندوجهی",
        "SHA-256 Checksum (optional)" to "چک‌سام SHA-256 (اختیاری)",
        "Adding and Enqueueing..." to "در حال افزودن به صف دانلود...",
        "Add and Download Model" to "افزودن و دانلود مدل",
        "These defaults apply to every new answer generated on this device." to "این تنظیمات پیش‌فرض برای همهٔ پاسخ‌های جدید روی این دستگاه اعمال می‌شوند.",
        "Auto-Unload Timer" to "زمان‌سنج تخلیهٔ خودکار مدل",
        "Automatically unloads idle model from RAM after inactivity to save battery and memory. 0 turns auto-unload off." to "برای صرفه‌جویی در باتری و حافظه، مدل بدون استفاده را پس از مدتی از RAM خارج می‌کند. مقدار صفر این قابلیت را خاموش می‌کند.",
        "Compact automatically at" to "فشرده‌سازی خودکار در",
        "When chat context fills this share of the active model memory, HooshMan automatically summarizes older turns. 0 turns it off." to "وقتی متن زمینهٔ گفت‌وگو به این سهم از حافظهٔ مدل فعال برسد، هوش من پیام‌های قدیمی‌تر را خودکار خلاصه می‌کند. مقدار صفر این قابلیت را خاموش می‌کند.",
        "Voice & Speech Preferences" to "ترجیحات صدا و گفتار",
        "Not downloaded" to "دانلود نشده",
        "Voice" to "صدا",
        "F2 (Female)" to "F2 (زنانه)",
        "M2 (Male)" to "M2 (مردانه)",
        "Speech Speed" to "سرعت گفتار",
        "Live Text Highlight" to "برجسته‌سازی زندهٔ متن",
        "BETA" to "آزمایشی",
        "Highlight words in real time as the voice model reads aloud" to "هنگام خواندن متن توسط مدل صوتی، واژه‌ها را به‌صورت زنده برجسته می‌کند.",
        "Enable Web Search" to "فعال‌سازی جست‌وجوی وب",
        "Allow supported models to look up current live web data" to "به مدل‌های پشتیبانی‌شده اجازه می‌دهد اطلاعات زنده و به‌روز وب را جست‌وجو کنند.",
        "SEARCH PROVIDER" to "ارائه‌دهندهٔ جست‌وجو",
        "API KEYS" to "کلیدهای API",
        "Keys are kept securely on this device." to "کلیدها در فضای خصوصی برنامه روی همین دستگاه نگهداری می‌شوند.",
        "OK" to "تأیید",
        "Paste key here" to "کلید را اینجا وارد کنید",
        "Hands-Free Voice" to "گفتار بدون دخالت دست",
        "Download Offline Voice Models" to "دانلود مدل‌های صوتی آفلاین",
        "Voice Mode uses local speech recognition and synthesis after the required models are downloaded. Supported languages depend on the installed models; voice assets are not bundled in the APK." to "حالت گفتار پس از دانلود مدل‌های لازم، تشخیص گفتار و تبدیل متن به گفتار را به‌صورت محلی اجرا می‌کند. زبان‌های پشتیبانی‌شده به مدل‌های نصب‌شده بستگی دارند و فایل‌های صوتی در APK قرار ندارند.",
        "Manage in Model Manager" to "مدیریت در بخش مدل‌ها",
        "Initializing Silero VAD, Whisper STT, and TinyVoca voice engines…" to "در حال راه‌اندازی موتورهای تشخیص سکوت، تبدیل گفتار به متن و تبدیل متن به گفتار…",
        "Preparing spoken reply…" to "در حال آماده‌سازی پاسخ صوتی…",
        "Interrupt" to "قطع پاسخ",
        "No chat models downloaded" to "هیچ مدل گفت‌وگویی دانلود نشده است",
        "Tap to open Model Manager" to "برای بازکردن مدیریت مدل‌ها لمس کنید",
        "Ask something about the image/file…" to "دربارهٔ تصویر یا فایل چیزی بپرسید…",
        "Image chat history" to "تاریخچهٔ گفت‌وگوی تصویری",
        "No image questions yet." to "هنوز پرسشی دربارهٔ تصویر ثبت نشده است.",
        "Clear all" to "پاک‌کردن همه",
        "New chat" to "گفت‌وگوی جدید",
        "(Unsupported)" to "(پشتیبانی‌نشده)",
        "Copied!" to "کپی شد!",
        "Image Preview" to "پیش‌نمایش تصویر",
        "Preview" to "پیش‌نمایش",
        "Retry" to "تلاش دوباره",
        "Report Crash to Repo" to "گزارش خطا به مخزن",
        "🧠 Persistent Memory" to "🧠 حافظهٔ پایدار",
        "Facts and instructions remembered across all chats" to "اطلاعات و دستورهایی که در همهٔ گفت‌وگوها به خاطر سپرده می‌شوند",
        "Add fact or rule (e.g. 'I prefer Kotlin')" to "افزودن واقعیت یا قانون (مثلاً «Kotlin را ترجیح می‌دهم»)",
        "Tell HooshMan 'Remember that...' in chat or add entries above." to "در گفت‌وگو به هوش من بگویید «به خاطر بسپار که…» یا موارد را در بالا اضافه کنید.",
        "Clear All" to "پاک‌کردن همه",
        "Clear all memories?" to "همهٔ حافظه‌ها پاک شوند؟",
        "This will permanently delete all saved user memories, preferences, and custom instructions." to "همهٔ حافظه‌های ذخیره‌شده، ترجیحات و دستورهای سفارشی برای همیشه حذف می‌شوند.",
        "Delete All" to "حذف همه",
        "📚 RAG Knowledge Base" to "📚 پایگاه دانش RAG",
        "Semantically indexed documents available to chat models" to "اسنادی که به‌صورت معنایی نمایه‌سازی شده‌اند و در اختیار مدل‌های گفت‌وگو قرار می‌گیرند",
        "Workspaces" to "فضاهای کاری",
        "Library Docs" to "اسناد کتابخانه",
        "Retrieval Parameters" to "پارامترهای بازیابی",
        "Top Chunks (Top-K):" to "تعداد بخش‌های برتر (Top-K):",
        "Min Relevance Threshold:" to "حداقل آستانهٔ ارتباط:",
        "Index File" to "نمایه‌سازی فایل",
        "Add Text / Note" to "افزودن متن / یادداشت",
        "Clear All Documents" to "پاک‌کردن همهٔ اسناد",
        "Add Document / Note to RAG" to "افزودن سند / یادداشت به RAG",
        "Title / Name" to "عنوان / نام",
        "e.g. Project Specifications.txt" to "مثلاً Project Specifications.txt",
        "Document Content" to "محتوای سند",
        "Paste document text, notes, guidelines, or code..." to "متن سند، یادداشت‌ها، راهنماها یا کد را وارد کنید...",
        "Index Text" to "نمایه‌سازی متن",
        "Delete Document?" to "سند حذف شود؟",
        "Clear RAG Knowledge Base?" to "پایگاه دانش RAG پاک شود؟",
        "Clear All" to "پاک‌کردن همه",
        "Use in chat" to "استفاده در گفت‌وگو",
        "Open / save image" to "بازکردن / ذخیرهٔ تصویر",
        "Delete mood log?" to "گزارش حال‌و‌هوا حذف شود؟",
        "Manage skills" to "مدیریت مهارت‌ها",
        "Tool calling" to "فراخوانی ابزار",
        "Changes apply to the next message in your current chat. Enable only the skills you need; each uses model context." to "تغییرات از پیام بعدی در گفت‌وگوی فعلی اعمال می‌شوند. فقط مهارت‌های موردنیاز را فعال کنید؛ هر مهارت بخشی از متن زمینهٔ مدل را مصرف می‌کند.",
        "Search skills" to "جست‌وجوی مهارت‌ها",
        "+ New skill" to "+ مهارت جدید",
        "Turn on all" to "فعال‌کردن همه",
        "Turn off all" to "خاموش‌کردن همه",
        "Gemma 4 models support tool calling with a compatible chat backend. Custom skills also work with other models and backends that support tool calling." to "مدل‌های Gemma 4 با موتور گفت‌وگوی سازگار از فراخوانی ابزار پشتیبانی می‌کنند. مهارت‌های سفارشی نیز با مدل‌ها و موتورهای دارای پشتیبانی فراخوانی ابزار کار می‌کنند.",
        "View" to "مشاهده",
        "Recent mood logs (up to 30, from the last 90 days)" to "گزارش‌های اخیر حال‌و‌هوا (حداکثر ۳۰ مورد از ۹۰ روز گذشته)",
        "Delete all mood logs" to "حذف همهٔ گزارش‌های حال‌و‌هوا",
        "Saved reminders (restored reminders are paused)" to "یادآوری‌های ذخیره‌شده (یادآوری‌های بازیابی‌شده متوقف هستند)",
        "Delete reminder" to "حذف یادآوری",
        "Edit" to "ویرایش",
        "Delete all mood logs?" to "همهٔ گزارش‌های حال‌و‌هوا حذف شوند؟",
        "This removes the mood logs stored in HooshMan. Existing chat messages are kept." to "گزارش‌های حال‌و‌هوای ذخیره‌شده در هوش من حذف می‌شوند؛ پیام‌های گفت‌وگو باقی می‌مانند.",
        "Custom prompt skill" to "مهارت دستور سفارشی",
        "Describe when the model should call this skill and the instructions it should follow. Custom skills cannot execute scripts or add device permissions." to "توضیح دهید مدل چه زمانی باید این مهارت را فراخوانی کند و چه دستورهایی را دنبال کند. مهارت‌های سفارشی نمی‌توانند اسکریپت اجرا کنند یا مجوز دستگاه اضافه کنند.",
        "Saving enables tool calling and this skill for the next message. Your model must support tool calling." to "با ذخیره، فراخوانی ابزار و این مهارت برای پیام بعدی فعال می‌شود. مدل شما باید از فراخوانی ابزار پشتیبانی کند.",
        "Name" to "نام",
        "When to use" to "زمان استفاده",
        "Instructions" to "دستورالعمل‌ها",
        "Persistent Long-Term Memory" to "حافظهٔ بلندمدت پایدار",
        "Voice Switcher" to "کلید تغییر صدا",
        "Save & enable" to "ذخیره و فعال‌سازی",
        "Enable dark visual appearance throughout the app (default)" to "فعال‌کردن ظاهر تاریک در سراسر برنامه (پیش‌فرض)",
        "Adapt UI accents for DeepSeek (Cyan), Gemma (Amber), Qwen (Violet), Llama (Green)" to "رنگ تأکیدی رابط را متناسب با مدل انتخابی تغییر می‌دهد: DeepSeek، Gemma، Qwen یا Llama.",
        "True pitch black background for AMOLED/OLED displays to conserve battery" to "پس‌زمینهٔ کاملاً سیاه برای نمایشگرهای AMOLED/OLED جهت کاهش مصرف باتری.",
        "Lower is deterministic and focused; higher produces more diverse text" to "مقدار کمتر پاسخ‌های متمرکزتر و قابل‌پیش‌بینی‌تر می‌دهد؛ مقدار بیشتر تنوع متن را افزایش می‌دهد.",
        "Nucleus sampling threshold (0.05 to 1.00)" to "آستانهٔ نمونه‌گیری هسته‌ای (۰٫۰۵ تا ۱٫۰۰).",
        "Limits token candidates to the K most likely tokens (1 to 100)" to "گزینه‌های تولید را به K توکن محتمل‌تر محدود می‌کند (۱ تا ۱۰۰).",
        "Longest answer in tokens. 0 lets the model decide naturally" to "حداکثر طول پاسخ برحسب توکن؛ مقدار صفر تصمیم را به خود مدل واگذار می‌کند.",
        "Automatically summarize older turns when context fills this percentage" to "وقتی متن زمینه به این درصد برسد، پیام‌های قدیمی‌تر به‌صورت خودکار خلاصه می‌شوند.",
        "Prepare prefill and decode token before model is ready for user input" to "پیش از دریافت ورودی کاربر، مرحلهٔ پیش‌پردازش و تولید توکن را آماده می‌کند.",
        "Show empty chat prompt suggestion chips and conversation starters" to "پیشنهادهای آماده و شروع‌کننده‌های گفت‌وگو را در صفحهٔ خالی نمایش می‌دهد.",
        "Unload inactive models from RAM to save memory and battery (1m, 5m, 15m, 30m, never)" to "مدل‌های بدون استفاده را پس از ۱، ۵، ۱۵ یا ۳۰ دقیقه از RAM خارج می‌کند؛ گزینهٔ هرگز نیز وجود دارد.",
        "Toggle between F2 (female) and M2 (male) voice" to "بین صدای F2 زنانه و M2 مردانه جابه‌جا می‌شود.",
        "1.0x / 1.25x / 1.5x speech playback speed multiplier" to "سرعت پخش گفتار را روی ۱، ۱٫۲۵ یا ۱٫۵ برابر تنظیم می‌کند.",
        "Downloadable on-device neural text-to-speech voice model; not bundled in the APK." to "مدل عصبی تبدیل متن به گفتار روی دستگاه دانلود می‌شود و داخل APK بسته‌بندی نشده است.",
        "Turn on real-time text word highlighting when voice model speaks" to "هنگام خواندن متن توسط مدل صوتی، واژه‌ها را به‌صورت زنده برجسته می‌کند.",
        "Automatically read aloud model responses when generation finishes" to "پس از پایان تولید، پاسخ مدل را به‌صورت خودکار با صدا می‌خواند.",
        "Code Auditor, ELI5, Proofreader, Translator system prompt presets" to "الگوهای دستور سیستمی برای بازبینی کد، توضیح ساده، ویرایش متن و ترجمه.",
        "Create, edit, and configure custom assistant instructions and prompt templates" to "دستورها و قالب‌های اختصاصی دستیار را ایجاد، ویرایش و پیکربندی کنید.",
        "Remember user identity, preferences, facts across chats" to "هویت، ترجیحات و اطلاعات کاربر را بین گفت‌وگوها به خاطر می‌سپارد.",
        "Automatically detect and save facts when you say 'Remember that...'" to "وقتی می‌گویید «به خاطر بسپار که…»، اطلاعات را خودکار تشخیص داده و ذخیره می‌کند.",
        "Browse, search, edit, or delete stored memories and learned facts" to "حافظه‌ها و اطلاعات آموخته‌شده را مشاهده، جست‌وجو، ویرایش یا حذف کنید.",
        "Permanently wipe all stored long-term memories and facts" to "همهٔ حافظه‌ها و اطلاعات بلندمدت ذخیره‌شده را برای همیشه پاک می‌کند.",
        "Limit movement and animated transitions for vestibular comfort" to "حرکت‌ها و گذارهای متحرک را برای راحتی افراد حساس به حرکت کاهش می‌دهد.",
        "Make buttons and interactive cards larger and easier to tap" to "دکمه‌ها و کارت‌های تعاملی را بزرگ‌تر و لمس آن‌ها را آسان‌تر می‌کند.",
        "Increase readability and border emphasis on glassmorphism cards" to "خوانایی متن و وضوح حاشیه‌های کارت‌های شیشه‌ای را افزایش می‌دهد.",
        "Calculator, local date/time, and document search tools for compatible LiteRT and GGUF models" to "ابزار ماشین‌حساب، تاریخ و ساعت محلی و جست‌وجوی سند برای مدل‌های سازگار LiteRT و GGUF.",
        "Enable, configure, and inspect individual agent tools, plugins, and custom skills" to "ابزارها، افزونه‌ها و مهارت‌های اختصاصی عامل را فعال، پیکربندی و بررسی کنید.",
        "Perform exact arithmetic evaluations, trigonometry, and unit math" to "محاسبات دقیق، توابع مثلثاتی و محاسبات واحدها را انجام می‌دهد.",
        "Allow models to check current system date, time, and timezone" to "به مدل اجازه می‌دهد تاریخ، ساعت و منطقهٔ زمانی فعلی دستگاه را بررسی کند.",
        "Connect Model Context Protocol HTTP/SSE tool servers and approve individual tools" to "سرورهای ابزار MCP از نوع HTTP/SSE را متصل کنید و مجوز هر ابزار را جداگانه تأیید کنید.",
        "Automated multi-step pipelines and autonomous agent tasks" to "گردش‌کارهای چندمرحله‌ای و وظایف خودکار عامل هوشمند.",
        "Pipe inputs and outputs across multiple on-device models" to "ورودی و خروجی را بین چند مدل روی دستگاه منتقل می‌کند.",
        "Ingest entire directories of PDFs or notes to summarize, classify, index" to "پوشه‌های کامل PDF و یادداشت‌ها را برای خلاصه‌سازی، دسته‌بندی و نمایه‌سازی وارد می‌کند.",
        "Orchestrate multi-step tasks with Python/JSON recipes, web validation, and memory updates" to "وظایف چندمرحله‌ای را با دستورهای Python/JSON، اعتبارسنجی وب و به‌روزرسانی حافظه هماهنگ می‌کند.",
        "Run maintenance, memory consolidation, or news aggregation workflows on schedule or while charging" to "نگهداری، یکپارچه‌سازی حافظه یا گردآوری خبر را طبق زمان‌بندی یا هنگام شارژ اجرا می‌کند.",
        "Submit workflow or automation feature proposal directly to the repository" to "پیشنهاد قابلیت گردش‌کار یا خودکارسازی را مستقیماً در مخزن ثبت کنید.",
        "Allow supported models to look up current live web data and verify facts" to "به مدل‌های پشتیبانی‌شده اجازه می‌دهد داده‌های زندهٔ وب را جست‌وجو و واقعیت‌ها را بررسی کنند.",
        "Choose DuckDuckGo, Brave Search, or Tavily search engine" to "موتور جست‌وجو را از میان DuckDuckGo، Brave Search یا Tavily انتخاب کنید.",
        "Enter personal API key for high-quality Brave Search results" to "کلید API شخصی را برای دریافت نتایج بهتر از Brave Search وارد کنید.",
        "Enter personal API key for Tavily AI research and structured search" to "کلید API شخصی Tavily را برای پژوهش هوش مصنوعی و جست‌وجوی ساختاریافته وارد کنید.",
        "Test query with active provider to verify internet connectivity and formatting" to "با ارائه‌دهندهٔ فعال یک پرس‌وجو اجرا کنید تا اتصال اینترنت و قالب پاسخ بررسی شود.",
        "Semantically search indexed documents and inject relevant context into chats" to "اسناد نمایه‌سازی‌شده را به‌صورت معنایی جست‌وجو و بخش‌های مرتبط را به گفت‌وگو اضافه می‌کند.",
        "potion-base-2M neural embedding search offline for meaning-based retrieval" to "بازیابی معنایی آفلاین با مدل بردارسازی عصبی potion-base-2M.",
        "Inspect indexed PDFs, text notes, total chunks count, or remove documents" to "PDFها و یادداشت‌های نمایه‌سازی‌شده، تعداد بخش‌ها و امکان حذف اسناد را بررسی کنید.",
        "Import and parse local documents into the on-device knowledge base" to "اسناد محلی را وارد و در پایگاه دانش روی دستگاه پردازش کنید.",
        "Configure retrieved chunk count, similarity threshold, and clear knowledge base" to "تعداد بخش‌های بازیابی‌شده و آستانهٔ شباهت را تنظیم یا پایگاه دانش را پاک کنید.",
        "Create, switch, and organize isolated document workspaces for multi-project RAG" to "فضاهای کاری جداگانه برای پروژه‌های مختلف RAG ایجاد، انتخاب و سازمان‌دهی کنید.",
        "Show tokens per second (t/s) and latency (ms) in the header pill" to "سرعت تولید توکن در ثانیه و تأخیر را در نوار بالای برنامه نمایش می‌دهد.",
        "Display live battery thermal reading in telemetry bar to monitor heat" to "دمای لحظه‌ای باتری را برای پایش گرمای دستگاه نمایش می‌دهد.",
        "Display available system RAM (GB free) indicator in telemetry bar" to "مقدار RAM آزاد سیستم را در نوار پایش نمایش می‌دهد.",
        "Show device performance benchmark rating button on model cards" to "دکمهٔ امتیاز آزمون عملکرد دستگاه را روی کارت‌های مدل نمایش می‌دهد.",
        "Choose Auto, Hardware NPU (Hexagon / NeuroPilot), Vulkan / LiteRT GPU, or ARM CPU safe mode" to "بین حالت خودکار، NPU سخت‌افزاری، GPU وولکان/LiteRT یا حالت امن CPU آرم انتخاب کنید.",
        "View detected Qualcomm/MediaTek NPU name, Vulkan GPU adapter, and chip specs" to "نام NPU کوالکام/مدیاتک، آداپتور GPU وولکان و مشخصات تراشه را مشاهده کنید.",
        "Measure and tune CPU threads, GPU, and NPU probe speeds for optimal latency" to "رشته‌های CPU و سرعت بررسی GPU/NPU را برای کاهش تأخیر اندازه‌گیری و تنظیم می‌کند.",
        "Default token context window capacity (2048, 4096, 8192 tokens)" to "ظرفیت پیش‌فرض پنجرهٔ متن زمینه (۲۰۴۸، ۴۰۹۶ یا ۸۱۹۲ توکن).",
        "Enter personal access read token for gated models (Gemma, Llama)" to "توکن دسترسی خواندن شخصی را برای مدل‌های محدودشده مانند Gemma و Llama وارد کنید.",
        "Open step-by-step tutorial on creating a free Hugging Face token" to "آموزش گام‌به‌گام ساخت توکن رایگان Hugging Face را باز کنید.",
        "Bind strictly to 127.0.0.1 loopback or expose authenticated API server on your local network" to "سرور را فقط روی 127.0.0.1 نگه دارید یا با احراز هویت در شبکهٔ محلی در دسترس قرار دهید.",
        "Configure listening port (1024-65535), reveal, copy, or regenerate the Bearer authentication token" to "درگاه شنونده را تنظیم و توکن احراز هویت Bearer را نمایش، کپی یا دوباره تولید کنید.",
        "Save custom instructions, context limits, and sampling parameters per model" to "دستورهای سفارشی، محدودیت متن زمینه و پارامترهای نمونه‌گیری را برای هر مدل ذخیره کنید.",
        "Edit GGUF/LiteRT specific sampling, template, and system instructions" to "پارامترهای نمونه‌گیری، قالب و دستورهای سیستمی ویژهٔ GGUF/LiteRT را ویرایش کنید.",
        "Inspect model files, attachments, and knowledge base vector storage" to "فایل‌های مدل، پیوست‌ها و فضای بردارهای پایگاه دانش را بررسی کنید.",
        "Delete temporary attachments and cache files to recover disk space" to "برای آزادکردن فضا، پیوست‌های موقت و فایل‌های حافظهٔ نهان را حذف کنید.",
        "View installed weights, file paths, and delete unused GGUF/LiteRT models" to "وزن‌های نصب‌شده و مسیر فایل‌ها را ببینید و مدل‌های بلااستفاده را حذف کنید.",
        "Export chat history, memories, workspaces, and portable settings to a portable ZIP archive" to "تاریخچهٔ گفت‌وگو، حافظه‌ها، فضاهای کاری و تنظیمات را در فایل ZIP پشتیبان بگیرید.",
        "Import saved chats, memories, workspaces, and portable settings from a ZIP backup archive" to "گفت‌وگوها، حافظه‌ها، فضاهای کاری و تنظیمات را از فایل ZIP بازیابی کنید.",
        "Automatically back up chats on change and optionally include photos, audio, and documents" to "با هر تغییر از گفت‌وگوها پشتیبان خودکار بگیرید و در صورت تمایل عکس، صدا و سند را نیز اضافه کنید.",
        "Local-first model processing by default; no automatic analytics or telemetry. Optional network services may send data to configured endpoints." to "پردازش مدل به‌صورت پیش‌فرض محلی است؛ تحلیل‌گر یا تله‌متری خودکار فعال نیست. سرویس‌های شبکه‌ای اختیاری ممکن است داده را به نشانی‌های تنظیم‌شده ارسال کنند.",
        "Local model data and conversations are stored on device; information sent to configured remote services is handled by those services." to "داده‌های مدل محلی و گفت‌وگوها روی دستگاه نگهداری می‌شوند؛ داده‌های ارسالی به سرویس‌های راه‌دور تابع سیاست همان سرویس‌ها هستند.",
        "Inspect JVM and native engine crash logs with sanitized system information" to "گزارش خطاهای JVM و موتور بومی را همراه با اطلاعات پالایش‌شدهٔ سیستم بررسی کنید.",
        "Open pre-filled issue report on repository with safe diagnostic report on clipboard" to "گزارش مسئلهٔ آماده را در مخزن باز کنید و گزارش عیب‌یابی ایمن را در کلیپ‌بورد کپی کنید.",
        "Delete all stored crash logs and diagnostic crash summaries" to "همهٔ گزارش‌های خطا و خلاصه‌های عیب‌یابی ذخیره‌شده را حذف کنید.",
        "Inspect Android version, device ABI, available memory, and runtime specs" to "نسخهٔ اندروید، ABI دستگاه، حافظهٔ آزاد و مشخصات زمان اجرا را بررسی کنید.",
        "Version info, developer, GitHub repository and update checks" to "اطلاعات نسخه، مخزن GitHub و وضعیت بررسی به‌روزرسانی‌ها.",
        "Check for newer HooshMan releases on GitHub and view release highlights" to "نسخه‌های جدید هوش من را در GitHub بررسی و تغییرات انتشار را مشاهده کنید.",
        "Inspect current release version features, improvements, and highlights" to "قابلیت‌ها، بهبودها و نکات مهم نسخهٔ فعلی را مشاهده کنید.",
        "Periodically check for newer GitHub releases in background and notify" to "در صورت فعال‌بودن، نسخه‌های جدید GitHub را به‌صورت دوره‌ای در پس‌زمینه بررسی و اطلاع‌رسانی می‌کند.",
        "Third-party open source licenses and software attribution" to "مجوزهای متن‌باز و اطلاعات انتساب نرم‌افزارهای شخص ثالث.",
        "GitHub repository, Hugging Face profile, privacy policy, and developer contact" to "مخزن GitHub، صفحهٔ Hugging Face، سیاست حریم خصوصی و راه ارتباط با پشتیبانی.",
        "Attribution and license details for upstream open-source components and model creators." to "اطلاعات انتساب و مجوز اجزای متن‌باز بالادستی و سازندگان مدل.",
        "Offline-first privacy policy, Apache 2.0 terms, and support contact." to "سیاست حریم خصوصی آفلاین‌محور، شرایط مجوز Apache 2.0 و راه ارتباط با پشتیبانی.",
        "Visually inspect top retrieved PDF figures when a Vision model is active (falls back to captions on text models)" to "هنگام فعال‌بودن مدل بینایی، شکل‌های مهم PDF را بررسی می‌کند؛ در مدل متنی از توضیح شکل‌ها استفاده می‌شود.",
        "Remove all indexed documents and vector chunks from local knowledge storage" to "همهٔ اسناد نمایه‌سازی‌شده و بخش‌های برداری را از پایگاه دانش محلی حذف می‌کند.",
        "Switch between General, Code Auditor, Simple ELI5, Proofreader, and Translator system prompt presets" to "بین الگوهای دستور سیستمی عمومی، بازبین کد، توضیح ساده، ویراستار و مترجم جابه‌جا شوید.",
        "Inspect device SoC chipset, CPU cores, and live available vs used system memory" to "تراشهٔ SoC، هسته‌های CPU و حافظهٔ مصرف‌شده و آزاد دستگاه را بررسی کنید.",
        "Inspect storage used by models, chat attachments, knowledge base, cache, and free internal space" to "فضای مصرف‌شده توسط مدل‌ها، پیوست‌ها، پایگاه دانش و حافظهٔ نهان و فضای آزاد داخلی را بررسی کنید.",
        "Add available photos, audio, and documents to the exported backup archive" to "عکس‌ها، فایل‌های صوتی و اسناد موجود را به فایل پشتیبان خروجی اضافه کنید.",
        "Override hardware accelerator backend, system instructions, and context window per model" to "موتور شتاب‌دهنده، دستورهای سیستمی و پنجرهٔ متن زمینه را برای هر مدل جداگانه تعیین کنید.",
        "MediaTek NPU, Qualcomm Hexagon QNN, Vulkan GPU, LiteRT-LM, and llama.cpp thread tuning" to "تنظیم NPU مدیاتک، Qualcomm Hexagon QNN، GPU وولکان، LiteRT-LM و رشته‌های llama.cpp.",
        "Add HTTP/SSE MCP endpoint URLs, optional Bearer tokens, discover tools, and approve tool permissions" to "نشانی‌های HTTP/SSE سرور MCP و توکن‌های Bearer اختیاری را اضافه کنید، ابزارها را کشف و مجوزشان را تأیید کنید.",
        "Create, edit, search, and toggle custom instruction-based tool skills" to "مهارت‌های ابزار مبتنی بر دستور را ایجاد، ویرایش، جست‌وجو و فعال یا غیرفعال کنید.",
        "Search the local RAG document index during tool calling" to "هنگام فراخوانی ابزار، نمایهٔ اسناد محلی RAG را جست‌وجو می‌کند.",
        "Calculate SHA-256, SHA-512, SHA-1, or MD5 text checksums offline" to "چک‌سام SHA-256، SHA-512، SHA-1 یا MD5 متن را به‌صورت آفلاین محاسبه می‌کند.",
        "Read device calendar events with permission or prepare calendar events for review" to "با مجوز کاربر رویدادهای تقویم را بخوانید یا رویداد جدیدی برای بازبینی آماده کنید.",
        "Prepare a location to open in your interactive maps app without accessing device GPS" to "مکان موردنظر را برای بازکردن در برنامهٔ نقشه آماده می‌کند و به GPS دستگاه دسترسی نمی‌گیرد.",
        "Start an interactive text adventure game using the kitchen adventure tool skill" to "با مهارت ماجراجویی آشپزخانه یک بازی متنی تعاملی آغاز کنید.",
        "Create visual learning cards and optional daily study reminders" to "کارت‌های یادگیری تصویری و یادآوری‌های روزانهٔ اختیاری برای مطالعه ایجاد کنید.",
        "Log mood history privately on-device or manage stored mood logs" to "تاریخچهٔ حال‌و‌هوا را به‌صورت خصوصی روی دستگاه ثبت و مدیریت کنید.",
        "Generate scannable offline QR codes for text or URLs" to "برای متن یا نشانی اینترنتی، کد QR قابل اسکن را به‌صورت آفلاین بسازید.",
        "Prepare approved Wikipedia lookups for factual verification" to "جست‌وجوهای تأییدشدهٔ ویکی‌پدیا را برای بررسی واقعیت آماده می‌کند.",
        "Prepare one-time or daily local notifications and manage saved reminders" to "اعلان محلی یک‌باره یا روزانه آماده و یادآوری‌های ذخیره‌شده را مدیریت کنید.",
        "Draft an email for user review in the device email app" to "پیش‌نویس ایمیل را برای بازبینی کاربر در برنامهٔ ایمیل دستگاه آماده می‌کند.",
        "Pick a random option from a list using text_spinner" to "با ابزار text_spinner یک گزینه را به‌صورت تصادفی از فهرست انتخاب می‌کند.",
        "Convert length, mass, volume, time, speed, data size, and temperature units offline" to "واحدهای طول، جرم، حجم، زمان، سرعت، اندازهٔ داده و دما را آفلاین تبدیل می‌کند.",
        "Count Unicode characters, words, lines, and UTF-8 bytes offline" to "تعداد نویسه‌های یونیکد، واژه‌ها، خط‌ها و بایت‌های UTF-8 را آفلاین می‌شمارد.",
        "APP" to "برنامه",
        "Personas" to "شخصیت‌ها",
        "Accessibility" to "دسترس‌پذیری",
        "Reduce motion, touch targets" to "کاهش حرکت و بزرگ‌ترکردن ناحیهٔ لمس",
        "AGENT & TOOLS" to "عامل هوشمند و ابزارها",
        "Agent and tools" to "عامل هوشمند و ابزارها",
        "Web search" to "جست‌وجوی وب",
        "Knowledge Base (RAG)" to "پایگاه دانش (RAG)",
        "Multi-step autonomous agent pipelines" to "گردش‌کارهای چندمرحله‌ای عامل هوشمند",
        "Telemetry & Thermal Guard" to "پایش عملکرد و دما",
        "MODELS AND CONNECTIONS" to "مدل‌ها و ارتباطات",
        "On device engine" to "موتور اجرا روی دستگاه",
        "Hugging Face token & Local API Server" to "توکن Hugging Face و سرور API محلی",
        "Model profiles" to "پروفایل مدل‌ها",
        "Storage and downloads" to "ذخیره‌سازی و دانلودها",
        "Usage & cache" to "میزان استفاده و حافظهٔ نهان",
        "DATA" to "داده‌ها",
        "Backup and import" to "پشتیبان‌گیری و واردکردن",
        "Export / restore" to "خروجی گرفتن / بازیابی",
        "100% offline" to "کاملاً آفلاین",
        "HELP" to "راهنما",
        "Visual Themes" to "تم‌های ظاهری",
        "Dark Mode" to "حالت تیره",
        "Dynamic Model Accent Themes" to "رنگ‌بندی پویای مدل‌ها",
        "Active Persona" to "شخصیت فعال",
        "Custom Model Instructions" to "دستورهای اختصاصی مدل",
        "Persistent Memory" to "حافظهٔ پایدار",
        "Enable Persistent Memory" to "فعال‌کردن حافظهٔ پایدار",
        "Remember user identity, facts, preferences, and custom rules across chats" to "به خاطر سپردن هویت، اطلاعات، ترجیحات و قواعد اختصاصی کاربر بین گفت‌وگوها",
        "Auto-Extract Memories" to "استخراج خودکار حافظه‌ها",
        "Agent & Tool Execution" to "اجرای عامل هوشمند و ابزارها",
        "Tool calling (experimental)" to "فراخوانی ابزارها (آزمایشی)",
        "Workflows & Automations" to "گردش‌کارها و خودکارسازی‌ها",
        "Chained Model Execution" to "اجرای زنجیره‌ای مدل‌ها",
        "Batch Document Automations" to "خودکارسازی گروهی اسناد",
        "Multi-Tool Agent Pipelines" to "گردش‌کار عامل با چند ابزار",
        "Scheduled & Conditional Triggers" to "محرک‌های زمان‌بندی‌شده و شرطی",
        "[Feature Request] Workflows Pipeline Proposal" to "[پیشنهاد قابلیت] پیشنهاد گردش‌کارهای زنجیره‌ای",
        "Delete neural search model?" to "مدل جست‌وجوی عصبی حذف شود؟",
        "Knowledge Base & Documents" to "پایگاه دانش و اسناد",
        "Enable RAG Knowledge Base" to "فعال‌کردن پایگاه دانش RAG",
        "Semantically search indexed documents and inject relevant context into chats." to "جست‌وجوی معنایی اسناد نمایه‌شده و افزودن متن مرتبط به گفت‌وگوها.",
        "VLM-Enhanced PDF Figures" to "تحلیل تصویری شکل‌های PDF با VLM",
        "Neural Semantic Search" to "جست‌وجوی معنایی عصبی",
        "Performance Telemetry Bar" to "نوار پایش عملکرد",
        "Show generation speed (t/s) and latency (ms) header pill" to "نمایش سرعت تولید (توکن بر ثانیه) و تأخیر (میلی‌ثانیه) در نوار بالایی",
        "Battery Temperature (°C)" to "دمای باتری (°C)",
        "Display live battery thermal reading in telemetry bar" to "نمایش لحظه‌ای دمای باتری در نوار پایش",
        "System Memory Indicator" to "نمایشگر حافظهٔ سیستم",
        "Display available RAM (GB free) in telemetry bar" to "نمایش RAM آزاد (گیگابایت) در نوار پایش",
        "Hardware & Accelerator" to "سخت‌افزار و شتاب‌دهنده",
        "Runtime Speed Tuner" to "تنظیم سرعت موتور اجرا",
        "Automatic Check for Updates" to "بررسی خودکار به‌روزرسانی‌ها",
        "Camera" to "دوربین",
        "Photos" to "عکس‌ها",
        "Audio file" to "فایل صوتی",
        "Files (RAG)" to "فایل‌ها (RAG)",
        "Knowledge Base" to "پایگاه دانش",
        "Choose a document for this chat" to "انتخاب سند برای این گفت‌وگو",
        "Clear all history?" to "همهٔ تاریخچه پاک شود؟",
        "Delete chat?" to "گفت‌وگو حذف شود؟",
        "Checking model for retry…" to "در حال بررسی مدل برای تلاش دوباره…",
        "This model previously crashed the app during native initialization. Try Anyway may crash the app again. A successful retry clears the device block." to "این مدل قبلاً هنگام راه‌اندازی موتور بومی باعث بسته‌شدن برنامه شده است. انتخاب «با این حال امتحان کن» ممکن است دوباره برنامه را از کار بیندازد. اجرای موفق، محدودیت ثبت‌شده برای دستگاه را پاک می‌کند.",
        "Trying this model anyway may cause out-of-memory errors or app instability." to "امتحان‌کردن این مدل ممکن است باعث کمبود حافظه یا ناپایداری برنامه شود.",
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
            return "وضعیت: ${it.groupValues[1]}\nمتن زمینه: ${it.groupValues[2]} توکن"
        }
        Regex("^❌ Diagnostic Error: (.+)$").matchEntire(text)?.let {
            return "❌ خطای عیب‌یابی: ${it.groupValues[1]}"
        }
        Regex("^(.+) requires a Hugging Face Access Token to download\\.$").matchEntire(text)?.let {
            return "برای دانلود ${it.groupValues[1]} به توکن دسترسی Hugging Face نیاز است."
        }
        Regex("^Name: (.+)$").matchEntire(text)?.let { return "نام: ${it.groupValues[1]}" }
        Regex("^Backend: (.+)$").matchEntire(text)?.let { return "موتور اجرا: ${it.groupValues[1]}" }
        Regex("^Capabilities: (.+)$").matchEntire(text)?.let { return "قابلیت‌ها: ${it.groupValues[1]}" }
        Regex("^Total Size: (.+)$").matchEntire(text)?.let { return "حجم کل: ${it.groupValues[1]}" }
        Regex("^Repository: (.+)$").matchEntire(text)?.let { return "مخزن: ${it.groupValues[1]}" }
        Regex("^Revision: (.+)$").matchEntire(text)?.let { return "بازبینی: ${it.groupValues[1]}" }
        Regex("^Repository files \\((\\d+)\\)$").matchEntire(text)?.let { return "فایل‌های مخزن (${it.groupValues[1]})" }
        Regex("^Automatic bundle files \\((\\d+)\\)$").matchEntire(text)?.let { return "فایل‌های خودکار بسته (${it.groupValues[1]})" }
        Regex("^Search Test Results \\((.+)\\)$").matchEntire(text)?.let { return "نتایج آزمایش جست‌وجو (${it.groupValues[1]})" }
        Regex("^Query: (.+)$").matchEntire(text)?.let { return "پرس‌وجو: ${it.groupValues[1]}" }
        Regex("^You: (.+)$").matchEntire(text)?.let { return "شما: ${it.groupValues[1]}" }
        Regex("^All \\((\\d+)\\)$").matchEntire(text)?.let { return "همه (${it.groupValues[1]})" }
        Regex("^(\\d+) docs$").matchEntire(text)?.let { return "${it.groupValues[1]} سند" }
        Regex("^(\\d+) chunks$").matchEntire(text)?.let { return "${it.groupValues[1]} بخش" }
        Regex("^(\\d+) of (\\d+) active in prompts$").matchEntire(text)?.let { return "${it.groupValues[1]} از ${it.groupValues[2]} مورد در دستورها فعال است" }
        Regex("^Delete the mood log for (.+)$").matchEntire(text)?.let { return "گزارش حال‌و‌هوای ${it.groupValues[1]} حذف شود؟" }
        Regex("^Remove (.+)\\?$").matchEntire(text)?.let { return "${it.groupValues[1]} حذف شود؟" }
        Regex("^This will permanently remove all (\\d+) documents and (\\d+) vector chunks from the on-device knowledge base\\.$").matchEntire(text)?.let {
            return "همهٔ ${it.groupValues[1]} سند و ${it.groupValues[2]} بخش برداری از پایگاه دانش روی دستگاه برای همیشه حذف می‌شوند."
        }
        Regex("^(.+) chunks • (.+) chars$").matchEntire(text)?.let { return "${it.groupValues[1]} بخش • ${it.groupValues[2]} نویسه" }
        Regex("^\\$\\{.*\\}$").matchEntire(text)?.let { return text }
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
