//11.1
//class TimeData(
//
//    private val minutes: Int,
//    private val seconds: Int
//) {
//    fun getInfo(): String = "Время: $minutes минут и $seconds секунд"
//
//    fun processData(): Int = minutes * 60 + seconds
//
//    fun getFullInfo(): String {
//        return "${getInfo()}\nОбщее количество секунд: ${processData()}"
//    }
//}
//
//fun main() {
//
//    val time = TimeData(5, 30)
//
//    println(time.getInfo())
//    println("Всего секунд: ${time.processData()}")
//
//    println("\n" + time.getFullInfo())
//
//    val time2 = TimeData(3, 45)
//    println("\n" + time2.getFullInfo())
//}

//11.2
//open class ObservationObject(
//    protected var name: String = "",
//    protected var x: Double = 0.0,
//    protected var y: Double = 0.0
//) {
//    open fun display(): String = "Объект: $name, Координаты: ($x, $y)"
//}
//
//class MovingObject(
//    name: String = "",
//    x: Double = 0.0,
//    y: Double = 0.0,
//    private var speed: Double = 0.0
//) : ObservationObject(name, x, y) {
//
//    fun getDistance(time: Double): Double = speed * time
//
//    fun getSpeed(): Double = speed
//    fun setSpeed(newSpeed: Double) { speed = newSpeed }
//
//    override fun display(): String = "${super.display()}, Скорость: ${"%.1f".format(speed)} м/с"
//}
//
//fun main() {
//    val obj = MovingObject("Объект А", 10.0, 20.0, 5.0)
//    println(obj.display())
//
//    val distance = obj.getDistance(60.0)
//    println("Пройденное расстояние: ${"%.1f".format(distance)} м")
//}

//11.3
//open class MobilePhone(
//    protected val brand: String,
//    protected val price: Double,
//    protected val memory: Int
//) {
//    open fun quality(): Double {
//        return if (price == 0.0) 0.0 else memory / price
//    }
//
//    open fun displayInfo() {
//        println("Марка: $brand")
//        println("Цена: $price руб.")
//        println("Объем памяти: $memory ГБ")
//        println("Качество Q: ${"%.3f".format(quality())}")
//    }
//}
//
//class MobilePhoneWithSIM(
//    brand: String,
//    price: Double,
//    memory: Int,
//    private val simCount: Int
//) : MobilePhone(brand, price, memory) {
//
//    override fun quality(): Double {
//        return super.quality() * simCount
//    }
//
//    override fun displayInfo() {
//        super.displayInfo()
//        println("Количество SIM-карт: $simCount")
//        println("Качество Qp: ${"%.3f".format(quality())}")
//    }
//}
//
//fun main() {
//    println("=== Класс 1-го уровня ===")
//    val phone1 = MobilePhone("Samsung", 25000.0, 128)
//    phone1.displayInfo()
//
//    println("\n=== Класс 2-го уровня ===")
//    val phone2 = MobilePhoneWithSIM("Xiaomi", 18000.0, 64, 2)
//    phone2.displayInfo()
//
//    println("\n=== Сравнение качества ===")
//    println("Телефон 1 (без SIM): Q = ${"%.3f".format(phone1.quality())}")
//    println("Телефон 2 (с SIM): Qp = ${"%.3f".format(phone2.quality())}")
//}