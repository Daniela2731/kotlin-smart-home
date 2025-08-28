fun main() {
    val tv = SmartTvDevice("Android TV", "Entertainment")
    val light = SmartLightDevice("Google Light", "Utility")
    val home = SmartHome(tv, light)

    home.turnOnTv()
    home.turnOnLight()

    home.increaseTvVolume()
    home.decreaseTvVolume()
    home.changeTvChannelToNext()
    home.changeTvChannelToPrevious()

    home.increaseLightBrightness()
    home.decreaseLightBrightness()

    home.printSmartTvInfo()
    home.printSmartLightInfo()

    home.turnOffAllDevices()

    println("Cantidad de dispositivos encendidos: ${home.deviceTurnOnCount}")
}
