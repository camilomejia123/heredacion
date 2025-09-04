public class main {
    public static void main(String[] args) {
        circulo c = new circulo("Rojo", 5);
        triangulo t = new triangulo("Verde", 6, 4);
        cuadrado q = new cuadrado("Azul", 3);

        System.out.println("Círculo: " + c.color + ", radio: " + c.radio);
        System.out.println("Triángulo: " + t.color + ", base: " + t.base + ", altura: " + t.altura);
        System.out.println("Cuadrado: " + q.color + ", lado: " + q.lado);
    }
}
