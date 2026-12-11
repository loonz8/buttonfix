import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property

abstract class ModExtension {

    ModExtension() {
        minecraftMax.convention(minecraftMin)
        versionLabel.convention(minecraftMin.zip(minecraftMax) { min, max ->
            min == max ? min : "${min}-${max}"
        })
        fullVersion.convention(modVersion.zip(versionLabel) { version, label -> "${version}+${label}" })
    }

    abstract Property<String> getModId()

    abstract Property<String> getModName()

    abstract Property<String> getModVersion()

    abstract Property<String> getModAuthor()

    abstract Property<Integer> getJavaVersion()

    abstract Property<String> getMinecraftMin()

    abstract Property<String> getMinecraftMax()

    abstract Property<String> getMinecraftVersionRange()

    abstract Property<String> getVersionLabel()

    abstract Property<String> getFullVersion()

    abstract Property<String> getLoaderRange()

    abstract MapProperty<String, String> getTemplateValues()
}
