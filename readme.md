**My_First_Android_App**

* Modify activity_main.xml
* Add Screenshot folder and screenshot image

Android Studio View:
![image](./Screenshot/Tutorial1B/AndroidStudioView.png)

Emmulator View:
![image](./Screenshot/Tutorial1B/EmulatorView.png)

## Tutorial 3: Frame Animation

The app loops through the 12 illustrated running frames from the tutorial's animation folder. Each frame is displayed for 210 ms. The animation starts when the activity gains focus and stops when it loses focus. The layout maintains a 4:5 image area in portrait and landscape.

![Portrait](./Screenshot/Tutorial3/Portrait.png)
![Landscape](./Screenshot/Tutorial3/Landscape.png)

To build the debug APK, run `./gradlew :app:assembleDebug`.

## Tutorial 4: ConstraintLayout

The app now includes Run and Stop buttons. They form a horizontal chain and share a baseline. The image retains its 4:5 ratio in portrait and landscape. The selected running state is retained when the screen rotates.

![Portrait](./Screenshot/Tutorial4/Portrait.png)
![Landscape](./Screenshot/Tutorial4/Landscape.png)
