COMPANY PROFILE - ANDROID STUDIO PROJECT (Lab Program 5)

Question: Create an app that shows a company profile. Place the company logo at the top
right corner and the company name in capital letters, centered. Display the company tagline,
a short description of the company, year founded, number of employees, services offered,
phone number, address, email, fax and website. Insert a horizontal line between the services
offered and the phone number.

HOW TO RUN
1. Android Studio > File > Open > choose this CompanyProfile folder.
2. Wait for Gradle sync to finish (needs internet the first time; it downloads Gradle 8.9).
   If asked about the Gradle JDK, choose the bundled "jbr-17" or "jbr-21".
3. Start an emulator (Device Manager > Pixel, API 34/35) and press Run.

FILES
- app/src/main/res/layout/activity_main.xml   -> the whole screen design
- app/src/main/res/drawable/microsoft_logo.xml -> company logo (vector)
- app/src/main/java/com/example/companyprofile/MainActivity.java -> loads the layout

To change the company details, edit the android:text values in activity_main.xml.
Java / XML, minimum Android 6.0 (API 23).
