📸 TrueFrame: Smart AI-Portrait Camera
TrueFrame is an intelligent Android camera application that ensures perfect portrait alignment using Real-Time Computer Vision. By utilizing Google's ML Kit and CameraX, the app guides users to align their faces within a specific frame before allowing a capture.

🛠️ Technical Dependencies
The app is built on a modern stack using the following libraries in build.gradle:

CameraX (androidx.camera): The backbone of the camera system.

camera-lifecycle: Binds the camera to the Android Activity lifecycle.

camera-view: Provides the PreviewView for the viewfinder.

camera-camera2: Core engine for high-quality image capture.

Google ML Kit (com.google.mlkit:face-detection): Provides the high-speed on-device face detection models.

Google Guava: Used for handling ListenableFuture objects returned by CameraX.

Material Components: Used for the modern UI, including the pill-shaped buttons and the fixed bottom control panel.

🏗️ Core Functional Logic
1. The Dynamic Circle (Smart Guide)
The app features a faceGuideCircle overlay. Its color logic is the heart of the "TrueFrame" experience:

Logic: Inside the ImageAnalysis.Analyzer, the app processes frames. If the FaceDetector returns a list where !faces.isEmpty(), it triggers a UI update.

The Switch:

Red (#FF0000): Indicates no face is detected. The "Take Picture" button is hidden (View.GONE) to prevent poorly framed shots.

Green (#49F7B5): Indicates a face is detected. The "Take Picture" button is revealed (View.VISIBLE).

Code Implementation: Uses setBackgroundTintList() to change the color without reloading the view assets.

2. Camera Switching (Front & Back)
Function: lensFacing is toggled between LENS_FACING_BACK and LENS_FACING_FRONT.

Execution: Each time the "Rotate" button is clicked, the cameraProvider.unbindAll() method is called to clear the current stream, and setupCamera() is re-invoked to bind the new lens.

3. Image Capture & Gallery Storage
Function: takePhoto()

Saving Logic: Instead of saving to a private app folder, it uses Android MediaStore API.

Pathing: Photos are saved to the public Pictures/TrueFrame folder. This allows the photos to immediately appear in the phone's default Gallery or Google Photos app.

Quality: Uses CAPTURE_MODE_MINIMIZE_LATENCY to ensure the photo is snapped exactly when the user clicks.

🎨 UI Design Decisions
Fixed Bottom Panel: A solid black bar at the bottom holds the controls. This provides a "Safe Zone" where buttons remain visible regardless of the camera's lighting or background.

Pill-Shaped Button: The "Capture" button uses a high-contrast White-on-Black theme to remain the focal point of the interaction.

Gradient Splash: The Home Screen uses a 45-degree linear gradient (#0B1424 to #162A4D) to create a premium, tech-focused first impression.

📂 Project Structure
HomeActivity.java: Handles the entry point, animations, and intent transitions.

MainActivity.java: Contains the CameraX setup, ML Kit analyzer, and MediaStore saving logic.

activity_main.xml: The layout using ConstraintLayout to keep the circle perfectly centered between the status bar and the bottom panel.

circle_overlay.xml: A custom drawable shape for the face guide.

🚀 Future Roadmap
[ ] Add "Glassmorphism" blur to the bottom control panel.

[ ] Implement AI filters (Grey-scale/Sepia) after capture.

[ ] Add a 3-second countdown timer once the green circle appears.
