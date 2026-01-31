package util;

import java.io.Serializable;

public class LSE<T> implements Serializable, ILSE<T> {

    private Nodo<T> primero;
    private int size;

    public LSE() {
        this.size = 0;
        this.primero = null;
    }

    @Override
    public void add(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (isEmpty()) {
            this.primero = nuevo;
        } else {
            Nodo<T> actual = this.primero;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        size++;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException("Para el indice: " + index);
        } else {
            if (index == 0) {
                return primero.getDato();
            } else {
                Nodo<T> actual = this.primero;
                int contador = 0;
                while (contador < index) {
                    actual = actual.getSiguiente();
                    contador++;
                }
                return actual.getDato();
            }
        }
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException("Para el indice: " + index);
        } else {
            if (index == 0) {
                primero = primero.getSiguiente();
            } else {
                Nodo<T> actual = this.primero;
                int contador = 0;
                while (contador < index - 1) {
                    actual = actual.getSiguiente();
                    contador++;
                }
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
            }
            size--;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return primero == null;
    }
}
