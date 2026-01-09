import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

@CacheableTask
abstract class CreateApiVersionFile : DefaultTask() {

  @get:InputFile
  @get:PathSensitive(PathSensitivity.ABSOLUTE)
  abstract val specificationFile: RegularFileProperty

  @get:OutputFile
  abstract val outputFile: RegularFileProperty

  @TaskAction
  fun action() {
    val version = Regex("""\s\sversion:\s"([\d.]+)"""").find(specificationFile.get().asFile.readText())
    outputFile.get().asFile.writeText(version!!.groupValues[1])
  }
}
