class Complex {
    int real;
    int imag;
    Complex(int r, int i) {
        real = r;
        imag = i;
    }
    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }
    void display() {
        System.out.println(real + " + " + imag + "i");
    }
    public static void main(String[] args) {
        Complex c1 = new Complex(3, 4);
        Complex c2 = new Complex(5, 6);
        Complex sum = c1.add(c2);
        System.out.print("Sum = ");
        sum.display();
    }
}

