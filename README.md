# مشروع: تطبيق بحث يوتيوب (YouTube Search App)
اعداد الطالب محمد احمد محمد ابو جلاله 1301220496
هذا مشروع بسيط لواجب *Mobile App Development 2*.
التطبيق يسمح بالبحث في يوتيوب باستخدام YouTube Data API  ويعرض النتائج في RecyclerView.

## شاشة التطبيق الرئيسية
تحتوي على 
مربع نص (EditText)
زر "بحث"(button)
شريط تحميل (ProgressBar)
قائمة (RecyclerView)يتم عرض داخلها ال item
##شاشة Item
تحتوي على
عنوان الفيديو (Video Title)
وصف مختصر (Description)
وقت نشر الفيديو (Publish Time)
اسم القناة (Channel Title)
الصورة المصغرة (Thumbnail)
## طريقة التشغيل
1. افتح المشروع في Android Studio.
2. تأكد أنك تستخدم Gradle و SDK مناسب .
3.عمل run للمشروع 
4.بداية التطبيق تظهر رسالة للمستخدم "أدخل كلمة البحث واضغط بحث".
5.زر البحث واضح، ومربع النص يستقبل النص بطريقة سهلة مع دعم زر "Enter" على الكيبورد
6. مربع نص (EditText) نكتب فيه كلمة البحث.
7. أدخل كلمة بحث، مثلاً "Flutter tutorial"، ثم أضغط زر "بحث".
8. يظهر شريط تحميل (ProgressBar) في المنتصف، وهذا يشير إلى أن التطبيق يتواصل مع YouTube API لجلب النتائج
9.بعد اكتمال التحميل تظهر قائمة الفيديوهات في قائمةRecyclerView
10.يمكنك التمرير صعوداً ونزولاً لتصفح كل النتائج بسهولة 
11.عند الضضغط على اي عنصر يقوم بالانتقال الى الفيديو مباشر على youtube

## ملفات مهمة
- `app/src/main/java/com/example/youtube_search_app/MainActivity.java`
- `app/src/main/java/com/example/youtube_search_app/ApiClient.java`
- `app/src/main/java/com/example/youtube_search_app/YouTubeApiService.java`
- `app/src/main/java/com/example/youtube_search_app/VideoAdapter.java`
- layouts في `app/src/main/res/layout/`
## مكتبات قمت باستعمالها 
1. Retrofit (com.squareup.retrofit2:retrofit)
مكتبة لعمل طلبات HTTP بسهولة ومرونة.
تسهّل الاتصال بـ APIs (مثل YouTube API).
تعطي واجهة برمجية بسيطة لتحويل طلبات الشبكة إلى استدعاءات دوال.

2. Retrofit Gson Converter (com.squareup.retrofit2:converter-gson)
إضافة لـ Retrofit لتحويل بيانات JSON تلقائيًا إلى كائنات Java/Kotlin باستخدام مكتبة Gson.
تسهّل عليك معالجة الردود من API بدون كتابة تحليل JSON يدوي.
3. Gson (com.google.code.gson:gson)
مكتبة لحويل JSON إلى كائنات Java والعكس.
تُستخدم داخليًا في Retrofit converter أو يمكن استخدامها منفردة لتحليل JSON.

4. Glide (com.github.bumptech.glide:glide)
مكتبة تحميل وعرض الصور من الإنترنت.
تحمّل صور الفيديوهات المصغرة (thumbnails) بكفاءة عالية وتدير التخزين المؤقت (caching).
سهلة الاستخدام وتدعم تحسينات الأداء.

5. Glide Annotation Processor (com.github.bumptech.glide:compiler)
تُستخدم مع Glide لإنشاء كود إضافي أثناء الترجمة لتسريع العمل وتحسين الأداء.
لازم تضيفها كمُعالج تعليقات (annotation processor).

6. RecyclerView (androidx.recyclerview:recyclerview)
عنصر واجهة مستخدم (Widget) لعرض قائمة قابلة للتمرير من العناصر.
تستخدم لعرض نتائج البحث (قائمة الفيديوهات) بشكل فعال وأنيق.

7. OkHttp (com.squareup.okhttp3:okhttp)
مكتبة شبكة HTTP قوية ومرنة تُستخدم عادةً تحت Retrofit.
مسؤولة عن تنفيذ طلبات الشبكة وإدارتها.

8. OkHttp Logging Interceptor (com.squareup.okhttp3:logging-interceptor)
إضافة لـ OkHttp لتسجيل (log) طلبات واستجابات الشبكة.
مفيدة أثناء التطوير لفهم ما يحدث في الشبكة وتصحيح الأخطاء.

