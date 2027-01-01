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

## Tutorial 5 Saving and Restoring State

The gallery opens with four national park photographs. Previous and Next cycle through the pictures in both directions. The current picture index is saved in the activity state during recreation and in SharedPreferences after each change so it is restored when the app opens again. The Runner button opens the Tutorial 4 animation screen.

The photographs are National Park Service images listed as public domain on Wikimedia Commons. They were cropped to a common 4:3 ratio for the gallery.

- [Grand Canyon](https://commons.wikimedia.org/wiki/File:Grand_Canyon_National_Park_GRCA9862.jpg)
- [Yellowstone](https://commons.wikimedia.org/wiki/File:Looking_south_over_Yellowstone_from_Gallatin_National_Forest_(14924610824).jpg)
- [Acadia](https://commons.wikimedia.org/wiki/File:Acadia_National_Park,_Maine_(5e76e4c7-b65c-4cd0-9a0b-9d0082e50fa8).jpg)
- [Yosemite](https://commons.wikimedia.org/wiki/File:Ansel_Adams-Half_Dome,_Apple_Orchard,_Yosemite.jpg)

### Device screenshots

![Portrait gallery](./Screenshot/Tutorial5/Portrait.png)
![Landscape gallery](./Screenshot/Tutorial5/Landscape.png)
