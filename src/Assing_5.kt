class Car(
    var make: String,
    var model: String,
    var year: Int,
    var mileage: Double
) {

    fun details() {
        println("Car Details:")
        println("Make: $make")
        println("Model: $model")
        println("Year: $year")
        println("Mileage: $mileage km")
    }

    fun drive(miles: Double) {
        mileage += miles
        println("Car driven for $miles km")
    }
}

fun main() {
    val myCar = Car("Toyota", "Camry", 2020, 25000.0)
    myCar.details()
    myCar.drive(500.0)
    myCar.details()
}
