package model;

public class ListaSimples<T> {
	private No<T> first;
	private int size;

	public ListaSimples() {
		this.first = null;
		this.size = 0;
	}

	public ListaSimples(No<T> first) {
		this.first = first;
	}

	// append Adiciona o elemento no final;
	// get Retorna um no dado um index;
	// index Retorna um indice de um elemento;
	// insert Insere um elemento em uma determinada posição;
	// last Retorna o ultimo elemento;
	// remove Remove um elemento dado o index;
	// total Retorna o total de elementos;

	public void append(T conteudo) throws IllegalArgumentException {
		if (conteudo == null)
			throw new IllegalArgumentException("Conteudo não pode ser nulo!!");

		if (first == null) {
			this.first = new No<T>(conteudo);
		} else {
			No<T> buffer = this.first;
			while (buffer.getNext() != null) {
				buffer = buffer.getNext();
			}
			buffer.setNext(new No<T>(conteudo));
		}
	}

	public No<T> get(int index) throws IllegalArgumentException {
		if (index < 0)
			throw new IllegalArgumentException("Index cannot be negative: " + index);

		if (this.first == null)
			throw new IllegalArgumentException("List is empty");

		No<T> buffer = first;
		for (int i = 0; i < index; i++) {
			if (buffer.getNext() == null)
				throw new IllegalArgumentException("Index out of bounds: " + index);
			buffer = buffer.getNext();
		}
		return buffer;
	}

	public int index(T content) throws IllegalArgumentException {
		if (content == null)
			throw new IllegalArgumentException("Conteudo não pode ser nulo!!");

		if (this.first == null)
			throw new IllegalArgumentException("List is empty");

		No<T> buffer = this.first;
		int i = 0;
		while (buffer != null) {
			if (buffer.getContent().equals(content)) {
				return i;
			} else {
				buffer = buffer.getNext();
				i++;
			}
		}

		throw new IllegalArgumentException("Index not found");
		// return -1;
	}

	public void insert(int index, T content) throws IllegalArgumentException {
		if (index < 0)
			throw new IllegalArgumentException("Index cannot be negative: " + index);
		if (content == null)
			throw new IllegalArgumentException("Conteudo não pode ser nulo!!");

		if (index == 0) {
			this.first = new No<T>(content, first);
		} else {
			No<T> previous = this.get(index - 1);
			No<T> old = previous.getNext();
			No<T> buffer = new No<T>(content, old);
			previous.setNext(buffer);
		}
	}

	private void kill(No<T> node) {
		node.setNext(null);
		node.setContent(null);
	}

	public No<T> last() throws IllegalArgumentException {
		if (this.first == null)
			throw new IllegalArgumentException("List is empty");

		No<T> aux = this.first;
		while (aux.getNext() != null) {
			aux = aux.getNext();
		}
		return aux;
	}

	public void remove(int index) throws IllegalArgumentException {
		if (index < 0)
			throw new IllegalArgumentException("Index cannot be negative: " + index);
		if (this.first == null)
			throw new IllegalArgumentException("List is empty");

		if (index == 0) {
			No<T> buffer = first;
			this.first = first.getNext();
			this.kill(buffer);
		} else {
			No<T> previous = this.get(index - 1);
			No<T> old = previous.getNext();
			previous.setNext(old.getNext());
			this.kill(old);
		}
	}

	public int total() {
		if (this.first == null)
			return 0;

		No<T> aux = this.first;
		int i = 1;
		while (aux.getNext() != null) {
			aux = aux.getNext();
			i++;
		}
		return i;
	}

	public int getSize() {
		return size;
	}
}
