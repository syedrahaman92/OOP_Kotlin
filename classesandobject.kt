/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

open class SmartDevice(val name: String, val category: String) {
    
    var deviceStatus = "online"
        protected set
    open val deviceType = "unknown"
    
    constructor(name: String, category: String, statusCode: Int) : this(name, category) {
        deviceStatus = when (statusCode) {
            0 -> "offline"
            1 -> "online"
            else -> "unknown"
        }
    }
    
    open fun turnOn() {
		println("Smart device is turned on.")
    }
    
    open fun turnOff() {
        println("Smart device is turned off.")
    }
    
    fun printDeviceInfo(){
        println("Device name: $name, category: $category, type: $deviceType")
    }
}


class SmartTvDevice(deviceName: String, deviceCategory: String) : SmartDevice (name = deviceName, category = deviceCategory) {
    
    override val deviceType = "Smart TV"

    private var speakerVolume by RangeRegulator(initialValue = 2, minValue = 0, maxValue = 100)

    private var channelNumber by RangeRegulator(initialValue = 1, minValue = 0, maxValue = 200)

    
//     var speakerVolume = 2
//         set(value) {
//             if (value in 0..100) {
//                 field = value
//             }
//         }
        
//     var channelNumber = 1
//         set(value) {
//             if (value in 0..200) {
//                 field = value
//             }
//         }
        
     fun increaseSpeakerVolume(){
         speakerVolume++
         println("Speaker volume increased to $speakerVolume.")
     }
     
    fun decreaseVolume(){
        speakerVolume--
        println("Speaker volume decreased to $speakerVolume.")
    }
    
    fun previousChannel(){
        channelNumber--
        println("Channel number deccreased to $channelNumber.")
    }
     
    fun nextChannel() {
        channelNumber++
        println("Channel number increased to $channelNumber.")
    }
     
    override fun turnOn() {
        super.turnOn()
        deviceStatus = "on"
        println(
            "$name is turned on. Speaker volume is set to $speakerVolume and channel number is " +
                "set to $channelNumber."
        )
    }

    override fun turnOff() {
        super.turnOff()
        deviceStatus = "off"
        println("$name turned off")
    }
}


class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {
        
    override val deviceType = "Smart Light"

    private var brightnessLevel by RangeRegulator(initialValue = 0, minValue = 0, maxValue = 100)

//     var brightnessLevel = 0
//         set(value) {
//             if (value in 0..100) {
//                 field = value
//             }
//         }

    fun increaseBrightness() {
        brightnessLevel++
        println("Brightness increased to $brightnessLevel.")
    }
    
    fun decreaseBrightness() {
        brightnessLevel--
        println("Brightness decreased to $brightnessLevel.")
    }
    
    override fun turnOn() {
        super.turnOn()
        deviceStatus = "on"
        brightnessLevel = 2
        println("$name turned on. The brightness level is $brightnessLevel.")
    }
    
    override fun turnOff() {
        super.turnOff()
        deviceStatus = "off"
        brightnessLevel = 0
        println("Smart Light turned off")
    }
}
    
class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {
    
    var deviceTurnOnCount = 0
        private set

    fun turnOnTv() {
        deviceTurnOnCount++
        smartTvDevice.turnOn()
    }

    fun turnOffTv() {
        deviceTurnOnCount--
        smartTvDevice.turnOff()
    }
    
    fun increaseTvVolume() {
        smartTvDevice.increaseSpeakerVolume()
    }

    fun changeTvChannelToNext() {
        smartTvDevice.nextChannel()
    }

    fun turnOnLight() {
        smartLightDevice.turnOn()
    }

    fun turnOffLight() {
        smartLightDevice.turnOff()
    }
    
    fun increaseLightBrightness() {
        smartLightDevice.increaseBrightness()
    }
    
    fun turnOffAllDevices() {
        turnOffTv()
        turnOffLight()
    }
    
    fun decreaseTvVolume() {
        smartTvDevice.decreaseVolume()
    }
    
    fun changeTvChannelToPrevious() {
        smartTvDevice.previousChannel()
    }
    fun printSmartTvInfo() {
        println(smartTvDevice.deviceStatus)
    }
    fun printSmartLightInfo(){
        println(smartLightDevice.deviceStatus)
    }  
    fun decreaseLightBrightness(){
        smartLightDevice.decreaseBrightness()
    }

}


class RangeRegulator(
    initialValue: Int,
    private val minValue: Int,
    private val maxValue: Int
) : ReadWriteProperty<Any?, Int> {
    
     var fieldData = initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Int {
         return fieldData
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
        if (value in minValue..maxValue) {
            fieldData = value
        }
    }
}


fun main() {
//    var smartDevice: SmartDevice = SmartTvDevice("Android TV", "Entertainment")
//    smartDevice.turnOn()
    
//     smartDevice = SmartLightDevice("Google Light", "Utility")
//     smartDevice.turnOn()
    var smartHome = SmartHome(SmartTvDevice("Android TV", "Entertainment"), SmartLightDevice("Google Light", "Utility"))
    smartHome.turnOnTv()
    smartHome.turnOffTv()
    smartHome.increaseTvVolume()
    smartHome.changeTvChannelToNext()
    smartHome.turnOnLight()
    smartHome.turnOffLight()
    smartHome.increaseLightBrightness()
    smartHome.turnOffAllDevices()
    smartHome.decreaseTvVolume()
    smartHome.changeTvChannelToPrevious()
    smartHome.printSmartTvInfo()
    smartHome.printSmartLightInfo()
    smartHome.decreaseLightBrightness()
    
}