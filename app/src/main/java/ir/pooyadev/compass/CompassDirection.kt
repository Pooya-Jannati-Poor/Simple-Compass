package ir.pooyadev.compass

enum class CompassDirection(val diName: String) {

    N("N"), NNE("NNE"), NE("NE"), ENE("ENE"),
    E("E"), ESE("ESE"), SE("SE"), SSE("SSE"),
    S("S"), SSW("SSW"), SW("SW"), WSW("WSW"),
    W("W"), WNW("WNW"), NW("NW"), NNW("NNW");

    companion object {
        fun fromDirection(azimuth: Float): CompassDirection {
            val index = ((azimuth + 11.25f) / 22.5f).toInt() % entries.size
            return entries[index]
        }
    }

}