import com.google.gson.annotations.SerializedName
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Personaje(
    val id: Int,
    @SerializedName("name") val nombre: String,
    @SerializedName("age") val edad: Int?,
    @SerializedName("birthdate") val fechaNacimiento: String?,
    @SerializedName("gender") val genero: String,
    @SerializedName("occupation") val ocupacion: String,
    @SerializedName("status") val estado: String,
    @SerializedName("phrases") val frases: List<String>,

    @SerializedName("portrait_path") val portraitPath: String
) : Parcelable {

    val urlImagen: String
        get() = "https://cdn.thesimpsonsapi.com/500$portraitPath"
}