
package Week2_workshop;

interface Q11Readable {
    void read();
}

interface Q11Writable {
    void write();
}

class Q11Book implements Q11Readable, Q11Writable {

    public void read() {
        System.out.println("Reading a book.");
    }

    public void write() {
        System.out.println("Writing a book.");
    }
}

public class qno11 {
    public static void main(String[] args) {
        Q11Book obj = new Q11Book();

        obj.read();
        obj.write();
    }
}
