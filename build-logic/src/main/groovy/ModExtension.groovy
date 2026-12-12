import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property

abstract class ModExtension {

    ModExtension() {
        minecraftMax.convention(minecraftMin)
        minecraftLabel.convention(minecraftMin.zip(minecraftMax) { min, max ->
            min == max ? min : "${min}-${max}"
        })
        releaseVersion.convention(modVersion.zip(minecraftLabel) { version, label -> "${version}+${label}" })
    }

    abstract Property<String> getModId()

    abstract Property<String> getModName()

    abstract Property<String> getModVersion()

    abstract Property<String> getModAuthor()

    abstract Property<Integer> getJavaVersion()

    abstract Property<String> getMinecraftMin()

    abstract Property<String> getMinecraftMax()

    abstract Property<String> getMinecraftVersionRange()

    abstract Property<String> getMinecraftLabel()

    abstract Property<String> getReleaseVersion()

    abstract Property<String> getLoaderRange()

    abstract MapProperty<String, String> getTemplateValues()
}
