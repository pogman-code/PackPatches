package app.packpatches.patches.deliveries.misc.restart

import app.morphe.patcher.Patcher
import app.morphe.patcher.PatcherConfig
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assumptions.assumeTrue
import java.io.File
import java.nio.file.Files
import kotlin.test.Test
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FixRestartPreferencesPatchTest {
    // The app is copyrighted, so its APK is not in the repository: see README.
    private val apk = System.getenv("DELIVERIES_APK")?.let(::File)

    @Test
    fun `patch applies to the supported app version`() {
        assumeTrue(apk?.isFile == true, "DELIVERIES_APK is not set")

        val temporaryFiles = Files.createTempDirectory("patcher").toFile()
        try {
            Patcher(PatcherConfig(apkFile = apk!!, temporaryFilesPath = temporaryFiles)).use { patcher ->
                patcher += setOf(fixRestartPreferencesPatch)
                val results = runBlocking { patcher().toList() }

                val result = results.single { it.patch == fixRestartPreferencesPatch }
                assertNull(result.exception, "Patch failed: ${result.exception}")

                val firstInstruction = RestartAppFingerprint.method.implementation!!.instructions.first()
                val reference = (firstInstruction as? ReferenceInstruction)?.reference.toString()
                assertTrue(reference.contains("->flushPreferences("), "First instruction is $reference")
            }
        } finally {
            temporaryFiles.deleteRecursively()
        }
    }
}
