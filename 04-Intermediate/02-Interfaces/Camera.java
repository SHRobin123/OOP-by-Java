// =============================================================
// Camera.java (used by Practice.java, Example 4)
// =============================================================

public interface Camera {

    void takePhoto();

    default String getInfo() {
        return "Camera: 50 MP";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Camera.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Camera
 *
 *  That is NOT a bug. Camera is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 4), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Camera একটা ইন্টারফেস, এতে main() নেই।
 *  Practice.java (Example 4) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  Camera prints NOTHING by itself. camera.takePhoto() runs
 *  Smartphone's takePhoto(), which prints:
 *     Nova X5 took a photo.
 *
 *  The default getInfo() returns "Camera: 50 MP". You never see it
 *  alone: Smartphone's getInfo() calls Camera.super.getInfo() and puts
 *  it in the middle of these lines:
 *     Phone info : Nova X5 | Camera: 50 MP | Music: MP3 player
 *     Camera view: Nova X5 | Camera: 50 MP | Music: MP3 player
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. camera.getInfo() does NOT print just "Camera: 50 MP". The variable
 *     type is Camera, but the object is a Smartphone, and Smartphone
 *     overrides getInfo(). The OBJECT decides which method runs.
 *     বাংলায়: camera.getInfo() শুধু "Camera: 50 MP" ছাপে না। ভেরিয়েবলের
 *     টাইপ Camera হলেও অবজেক্টটা Smartphone, আর কোন মেথড চলবে সেটা ঠিক
 *     করে অবজেক্ট।
 *
 *  2. An abstract method in an interface has NO body. Writing
 *     void takePhoto() { }  gives:
 *         error: interface abstract methods cannot have body
 *     If you want a body, write a "default" method, like getInfo().
 *     বাংলায়: ইন্টারফেসের abstract মেথডে body থাকে না; দিলে ওপরের error
 *     আসে। body দিতে চাইলে getInfo()-এর মতো default মেথড লিখতে হয়।
 */
