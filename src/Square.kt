class Square: Shape("Square") {
    private var length: Int = 0
    private var height: Int = 0

    override fun printDimensions() {
        println("Length: $length, Height: $height")
    }

    override fun getArea(): Double {
        return (length * height).toDouble()
    }

    fun setDimensions(length: Int, height: Int) {
        this.length = length
        this.height = height
    }
}