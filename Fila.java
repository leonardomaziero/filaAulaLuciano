import java.util.NoSuchElementException;

class Fila<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    public Fila() {
        front = null;
        rear = null;
        size = 0;
    }

    public void adicionar(T elemento) {
        Node<T> newNode = new Node<>(elemento);
        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public T removerProximo() {
        if (isEmpty()) {
            throw new NoSuchElementException("Fila vazia");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T visualizarPrimeiro() {
        if (isEmpty()) {
            throw new NoSuchElementException("Fila vazia");
        }
        return front.data;
    }

    public void listarElementos() {
        if (isEmpty()) {
            System.out.println("Fila vazia");
            return;
        }
        Node<T> current = front;
        System.out.print("[");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(", ");
            }
            current = current.next;
        }
        System.out.println("]");
    }

    public int getTamanho() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

class Cliente {
    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Cliente{nome='" + nome + "', cpf='" + cpf + "'}";
    }
}

class Chamado {
    private int numero;
    private String descricao;

    public Chamado(int numero, String descricao) {
        this.numero = numero;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Chamado{numero=" + numero + ", descricao='" + descricao + "'}";
    }
}

class Pedido {
    private int numero;
    private double valor;

    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Pedido{numero=" + numero + ", valor=" + valor + "}";
    }
}

