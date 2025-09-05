import java.util.Scanner

fun main() {
    val input = Scanner(System.`in`)

    val triangle: Shape = Triangle()
    val equilateralTriangle: Shape = EquilateralTriangle()
    val circle: Shape = Circle()
    val square: Shape = Square()

    //Triangle
    println("For Triangle:")
    print("Enter side 1 of triangle: ")
    val side1 = input.nextInt()
    print("Enter side 2 of triangle: ")
    val side2 = input.nextInt()
    print("Enter side 3 of triangle: ")
    val side3 = input.nextInt()
    (triangle as Triangle).setDimensions(side1, side2, side3)
    println("Shape Name: ${triangle.name}")
    println("Dimensions: ")
    triangle.printDimensions()
    println("Area: ${triangle.getArea()}")



    //Equilateral Triangle
    println("\nFor Equilateral Triangle: ")
    print("Enter the side length of equilateral triangle: ")
    (equilateralTriangle as EquilateralTriangle).setDimensions(input.nextInt())
    println("Shape Name: ${equilateralTriangle.name}")
    println("Dimensions: ")
    equilateralTriangle.printDimensions()
    println("Area: ${equilateralTriangle.getArea()}")




    //Circle
    println("\nFor Circle: ")
    print("Enter the radius of the circle: ")
    (circle as Circle).setDimensions(input.nextInt())
    println("Shape Name: ${circle.name}")
    println("Dimensions: ")
    circle.printDimensions()
    println("Area: ${circle.getArea()}")



    //Square
    println("\nFor Square (or Rectangle): ")
    print("Enter the length: ")
    val length = input.nextInt()
    print("Enter the height: ")
    val height = input.nextInt()
    (square as Square).setDimensions(length, height)
    println("Shape Name: ${square.name}")
    println("Dimensions: ")
    square.printDimensions()
    println("Area: ${square.getArea()}")



}