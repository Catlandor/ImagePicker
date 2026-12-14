package io.github.catlandor.imagepicker

import android.app.Activity
import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import io.github.catlandor.imagepicker.sample.MainActivity
import io.github.catlandor.imagepicker.sample.R
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream

@RunWith(AndroidJUnit4::class)
class CameraAndGalleryPickerTests {
    private val threadTimeout = 5000L

    private lateinit var instrumentation: Instrumentation
    private lateinit var device: UiDevice
    private lateinit var resources: Resources

    @Before
    fun startMainActivityFromHomeScreen() {
        instrumentation = InstrumentationRegistry.getInstrumentation()
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        resources = InstrumentationRegistry.getInstrumentation().targetContext.resources

        Intents.init()
        mockMediaSelection(InstrumentationRegistry.getInstrumentation().targetContext)
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @get:Rule
    var activityScenarioRule = activityScenarioRule<MainActivity>()

    @Test
    fun addProfileImage_PhotoOption_PhotoAdded() {
        onView(withId(R.id.fab_add_photo)).perform(click())

        // Now click on the button in your app that launches the camera.
        onView(withId(R.id.lytCameraPick)).perform(click())

        TestUtils.tryClickCameraLocationAllowButton(
            device,
            threadTimeout,
            openCameraFunc = {
                device.wait(
                    Until.hasObject(By.displayId(R.id.fab_add_photo)),
                    threadTimeout
                )

                onView(withId(R.id.fab_add_photo)).perform(click())
                onView(withId(R.id.lytCameraPick)).perform(click())
            }
        )

        val cameraButtons =
            arrayOf<String?>(TestUtils.CAMERA_BUTTON_SHUTTER, TestUtils.CAMERA_BUTTON_DONE)

        TestUtils.executeUiAutomatorActions(device, cameraButtons, threadTimeout)

        // The uCrop screen is built with Jetpack Compose, so it is driven via UI Automator
        // using the content descriptions of its controls.
        val rotateDescription = resources.getString(R.string.ucrop_rotate)
        device.wait(Until.hasObject(By.desc(rotateDescription)), threadTimeout)

        // Open the "Rotate" tab
        device.findObject(By.desc(rotateDescription)).click()
        device.wait(Until.hasObject(By.text(rotateDescription)), threadTimeout)

        // Rotate by 90 degrees: the right-most control described as "Rotate"
        device
            .findObjects(By.desc(rotateDescription))
            .maxBy { it.visibleBounds.right }
            .click()

        clickUCropConfirmButton()

        onView(withId(R.id.fab_add_photo)).check(matches(isDisplayed()))
    }

    @Test
    fun addProfileImage_GalleryOption_ImageAdded() {
        onView(withId(R.id.fab_add_photo)).perform(click())

        // Following call opens the gallery, which is mocked (see 'mockMediaSelection')
        onView(withId(R.id.lytGalleryPick)).perform(click())

        clickUCropConfirmButton()

        onView(withId(R.id.fab_add_photo)).check(matches(isDisplayed()))
    }

    /**
     * Clicks the confirm (check mark) button in the toolbar of the uCrop screen.
     * Its content description can equal the one of the "Crop" tab in the bottom bar,
     * so the top-most match is the toolbar button.
     */
    private fun clickUCropConfirmButton() {
        val confirmDescription = resources.getString(R.string.ucrop_menu_crop)
        device.wait(Until.hasObject(By.desc(confirmDescription)), threadTimeout)

        device
            .findObjects(By.desc(confirmDescription))
            .minBy { it.visibleBounds.top }
            .click()

        device.wait(
            Until.hasObject(By.res(resources.getResourceName(R.id.fab_add_photo))),
            threadTimeout
        )
    }

    private fun mockMediaSelection(context: Context) {
        val assetManager = InstrumentationRegistry.getInstrumentation().context
        val inputStream = assetManager.assets.open("TestImage.png")
        val tempFile = File(context.filesDir, "temp_image.png")
        val outputStream = FileOutputStream(tempFile)

        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }

        val uri = Uri.fromFile(tempFile)

        val resultData = Intent()
        resultData.data = uri

        intending(hasAction(Intent.ACTION_GET_CONTENT))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, resultData))
    }
}
