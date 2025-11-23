import java.util.*;

// 1. Интерфейс бинарного дерева
interface BinaryTree<T extends Comparable<T>> {
    /**
     * Добавляет элемент в дерево
     * @param element элемент для добавления
     */
    void add(T element);
    
    /**
     * Удаляет элемент из дерева
     * @param element элемент для удаления
     * @return true если элемент был удален, false если элемент не найден
     */
    boolean remove(T element);
    
    /**
     * Проверяет, содержится ли элемент в дереве
     * @param element искомый элемент
     * @return true если элемент найден, false в противном случае
     */
    boolean contains(T element);
    
    /**
     * Проверяет, пусто ли дерево
     * @return true если дерево пусто, false в противном случае
     */
    boolean isEmpty();
    
    /**
     * Возвращает количество элементов в дереве
     * @return количество элементов
     */
    int size();
    
    /**
     * Очищает дерево
     */
    void clear();
    
    /**
     * Возвращает высоту дерева
     * @return высота дерева
     */
    int height();
    
    /**
     * Обход в прямом порядке (pre-order)
     * @return список элементов в порядке pre-order
     */
    List<T> preOrder();
    
    /**
     * Обход в симметричном порядке (in-order)
     * @return список элементов в порядке in-order
     */
    List<T> inOrder();
    
    /**
     * Обход в обратном порядке (post-order)
     * @return список элементов в порядке post-order
     */
    List<T> postOrder();
    
    /**
     * Обход в ширину (level-order)
     * @return список элементов в порядке level-order
     */
    List<T> levelOrder();
    
    /**
     * Находит минимальный элемент в дереве
     * @return минимальный элемент
     * @throws NoSuchElementException если дерево пусто
     */
    T min();
    
    /**
     * Находит максимальный элемент в дереве
     * @return максимальный элемент
     * @throws NoSuchElementException если дерево пусто
     */
    T max();
}

// 2. Реализация бинарного дерева поиска (BST)
class BinarySearchTree<T extends Comparable<T>> implements BinaryTree<T> {
    
    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        
        Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    private Node<T> root;
    private int size;
    
    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }
    
    @Override
    public void add(T element) {
        root = addRecursive(root, element);
    }
    
    private Node<T> addRecursive(Node<T> current, T element) {
        if (current == null) {
            size++;
            return new Node<>(element);
        }
        
        int cmp = element.compareTo(current.data);
        if (cmp < 0) {
            current.left = addRecursive(current.left, element);
        } else if (cmp > 0) {
            current.right = addRecursive(current.right, element);
        }
        // Если элемент уже существует, ничего не делаем
        
        return current;
    }
    
    @Override
    public boolean remove(T element) {
        int oldSize = size;
        root = removeRecursive(root, element);
        return size < oldSize;
    }
    
    private Node<T> removeRecursive(Node<T> current, T element) {
        if (current == null) {
            return null;
        }
        
        int cmp = element.compareTo(current.data);
        if (cmp < 0) {
            current.left = removeRecursive(current.left, element);
        } else if (cmp > 0) {
            current.right = removeRecursive(current.right, element);
        } else {
            // Узел для удаления найден
            size--;
            
            // Случай 1: нет детей или один ребенок
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }
            
            // Случай 2: два ребенка
            // Находим минимальный элемент в правом поддереве
            current.data = findMin(current.right).data;
            // Удаляем минимальный элемент из правого поддерева
            current.right = removeRecursive(current.right, current.data);
            size++; // Компенсируем уменьшение размера при рекурсивном удалении
        }
        
        return current;
    }
    
    private Node<T> findMin(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    
    @Override
    public boolean contains(T element) {
        return containsRecursive(root, element);
    }
    
    private boolean containsRecursive(Node<T> current, T element) {
        if (current == null) {
            return false;
        }
        
        int cmp = element.compareTo(current.data);
        if (cmp == 0) {
            return true;
        } else if (cmp < 0) {
            return containsRecursive(current.left, element);
        } else {
            return containsRecursive(current.right, element);
        }
    }
    
    @Override
    public boolean isEmpty() {
        return root == null;
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public void clear() {
        root = null;
        size = 0;
    }
    
    @Override
    public int height() {
        return heightRecursive(root);
    }
    
    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(heightRecursive(node.left), heightRecursive(node.right));
    }
    
    @Override
    public List<T> preOrder() {
        List<T> result = new ArrayList<>();
        preOrderRecursive(root, result);
        return result;
    }
    
    private void preOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            result.add(node.data);
            preOrderRecursive(node.left, result);
            preOrderRecursive(node.right, result);
        }
    }
    
    @Override
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrderRecursive(root, result);
        return result;
    }
    
    private void inOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            inOrderRecursive(node.left, result);
            result.add(node.data);
            inOrderRecursive(node.right, result);
        }
    }
    
    @Override
    public List<T> postOrder() {
        List<T> result = new ArrayList<>();
        postOrderRecursive(root, result);
        return result;
    }
    
    private void postOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            postOrderRecursive(node.left, result);
            postOrderRecursive(node.right, result);
            result.add(node.data);
        }
    }
    
    @Override
    public List<T> levelOrder() {
        List<T> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        
        Queue<Node<T>> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            result.add(current.data);
            
            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }
        
        return result;
    }
    
    @Override
    public T min() {
        if (isEmpty()) {
            throw new NoSuchElementException("Tree is empty");
        }
        return findMin(root).data;
    }
    
    @Override
    public T max() {
        if (isEmpty()) {
            throw new NoSuchElementException("Tree is empty");
        }
        return findMax(root).data;
    }
    
    private Node<T> findMax(Node<T> node) {
        while (node.right != null) {
            node = node.right;
        }
        return node;
    }
    
    // Вспомогательный метод для красивого вывода дерева
    public void printTree() {
        printTreeRecursive(root, 0);
    }
    
    private void printTreeRecursive(Node<T> node, int level) {
        if (node == null) {
            return;
        }
        
        printTreeRecursive(node.right, level + 1);
        
        if (level != 0) {
            for (int i = 0; i < level - 1; i++) {
                System.out.print("│   ");
            }
            System.out.println("└── " + node.data);
        } else {
            System.out.println(node.data);
        }
        
        printTreeRecursive(node.left, level + 1);
    }
    
    @Override
    public String toString() {
        return inOrder().toString();
    }
}

// 3. Демонстрация работы
public class BinaryTreeDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация BinarySearchTree ===");
        demoBinarySearchTree();
        
        System.out.println("\n=== Демонстрация обходов дерева ===");
        demoTreeTraversals();
        
        System.out.println("\n=== Демонстрация операций ===");
        demoOperations();
        
        System.out.println("\n=== Демонстрация исключений ===");
        demoExceptions();
    }
    
    private static void demoBinarySearchTree() {
        BinaryTree<Integer> tree = new BinarySearchTree<>();
        
        System.out.println("Добавляем элементы: 50, 30, 70, 20, 40, 60, 80");
        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);
        tree.add(60);
        tree.add(80);
        
        System.out.println("Размер дерева: " + tree.size());
        System.out.println("Высота дерева: " + tree.height());
        System.out.println("Минимальный элемент: " + tree.min());
        System.out.println("Максимальный элемент: " + tree.max());
        System.out.println("Пустое ли дерево: " + tree.isEmpty());
        
        System.out.println("\nВизуализация дерева:");
        ((BinarySearchTree<Integer>) tree).printTree();
    }
    
    private static void demoTreeTraversals() {
        BinaryTree<String> tree = new BinarySearchTree<>();
        
        tree.add("F");
        tree.add("B");
        tree.add("G");
        tree.add("A");
        tree.add("D");
        tree.add("I");
        tree.add("C");
        tree.add("E");
        tree.add("H");
        
        System.out.println("Дерево: " + tree);
        System.out.println("Pre-order: " + tree.preOrder());
        System.out.println("In-order: " + tree.inOrder());
        System.out.println("Post-order: " + tree.postOrder());
        System.out.println("Level-order: " + tree.levelOrder());
        
        System.out.println("\nВизуализация дерева:");
        ((BinarySearchTree<String>) tree).printTree();
    }
    
    private static void demoOperations() {
        BinaryTree<Integer> tree = new BinarySearchTree<>();
        
        // Добавление элементов
        System.out.println("Добавляем элементы: 8, 3, 10, 1, 6, 14, 4, 7, 13");
        tree.add(8);
        tree.add(3);
        tree.add(10);
        tree.add(1);
        tree.add(6);
        tree.add(14);
        tree.add(4);
        tree.add(7);
        tree.add(13);
        
        System.out.println("Исходное дерево (in-order): " + tree.inOrder());
        System.out.println("Размер: " + tree.size());
        
        // Поиск элементов
        System.out.println("\nПоиск элементов:");
        System.out.println("Содержит 6: " + tree.contains(6));
        System.out.println("Содержит 99: " + tree.contains(99));
        
        // Удаление элементов
        System.out.println("\nУдаляем элементы:");
        System.out.println("Удален 6: " + tree.remove(6));
        System.out.println("Дерево после удаления 6: " + tree.inOrder());
        System.out.println("Размер: " + tree.size());
        
        System.out.println("Удален 10: " + tree.remove(10));
        System.out.println("Дерево после удаления 10: " + tree.inOrder());
        System.out.println("Размер: " + tree.size());
        
        System.out.println("Удален 99 (не существует): " + tree.remove(99));
        System.out.println("Дерево после попытки удаления 99: " + tree.inOrder());
        
        // Очистка дерева
        System.out.println("\nОчищаем дерево:");
        tree.clear();
        System.out.println("Пустое ли дерево: " + tree.isEmpty());
        System.out.println("Размер: " + tree.size());
    }
    
    private static void demoExceptions() {
        BinaryTree<Integer> tree = new BinarySearchTree<>();
        
        try {
            tree.min();
        } catch (NoSuchElementException e) {
            System.out.println("Поймано исключение при min(): " + e.getClass().getSimpleName());
        }
        
        try {
            tree.max();
        } catch (NoSuchElementException e) {
            System.out.println("Поймано исключение при max(): " + e.getClass().getSimpleName());
        }
        
        // Добавляем элементы и проверяем корректность
        tree.add(5);
        tree.add(2);
        tree.add(8);
        
        try {
            System.out.println("Минимальный элемент: " + tree.min());
            System.out.println("Максимальный элемент: " + tree.max());
        } catch (NoSuchElementException e) {
            System.out.println("Неожиданное исключение: " + e.getMessage());
        }
    }
}