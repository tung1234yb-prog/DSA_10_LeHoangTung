import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class BST {

    private static class Node {
        String key;
        Integer val;
        Node left;
        Node right;
        int size;

        Node(String key, Integer val, int size) {
            this.key = key;
            this.val = val;
            this.size = size;
        }
    }

    private Node root;

    public int size() {
        return size(root);
    }

    private int size(Node x) {
        return x == null ? 0 : x.size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public Integer get(String key) {
        Node x = root;
        while (x != null) {
            int cmp = key.compareTo(x.key);
            if (cmp < 0) {
                x = x.left;
            } else if (cmp > 0) {
                x = x.right;
            } else {
                return x.val;
            }
        }
        return null;
    }

    public void put(String key, Integer val) {
        root = put(root, key, val);
    }

    private Node put(Node x, String key, Integer val) {
        if (x == null) return new Node(key, val, 1);
        int cmp = key.compareTo(x.key);
        if (cmp < 0) {
            x.left = put(x.left, key, val);
        } else if (cmp > 0) {
            x.right = put(x.right, key, val);
        } else {
            x.val = val;
        }
        x.size = 1 + size(x.left) + size(x.right);
        return x;
    }

    public void delete(String key) {
        root = delete(root, key);
    }

    private Node delete(Node x, String key) {
        if (x == null) return null;
        int cmp = key.compareTo(x.key);
        if (cmp < 0) {
            x.left = delete(x.left, key);
        } else if (cmp > 0) {
            x.right = delete(x.right, key);
        } else {
            if (x.right == null) return x.left;
            if (x.left == null) return x.right;
            Node t = x;
            x = min(t.right);
            x.right = deleteMin(t.right);
            x.left = t.left;
        }
        x.size = 1 + size(x.left) + size(x.right);
        return x;
    }

    public void deleteMin() {
        if (root != null) root = deleteMin(root);
    }

    private Node deleteMin(Node x) {
        if (x.left == null) return x.right;
        x.left = deleteMin(x.left);
        x.size = 1 + size(x.left) + size(x.right);
        return x;
    }

    public String min() {
        if (root == null) return null;
        return min(root).key;
    }

    private Node min(Node x) {
        while (x.left != null) x = x.left;
        return x;
    }

    public String max() {
        if (root == null) return null;
        Node x = root;
        while (x.right != null) x = x.right;
        return x.key;
    }

    public String floor(String key) {
        Node x = root;
        String best = null;
        while (x != null) {
            int cmp = key.compareTo(x.key);
            if (cmp == 0) return x.key;
            if (cmp < 0) {
                x = x.left;
            } else {
                best = x.key;
                x = x.right;
            }
        }
        return best;
    }

    public String ceiling(String key) {
        Node x = root;
        String best = null;
        while (x != null) {
            int cmp = key.compareTo(x.key);
            if (cmp == 0) return x.key;
            if (cmp < 0) {
                best = x.key;
                x = x.left;
            } else {
                x = x.right;
            }
        }
        return best;
    }

    public int rank(String key) {
        Node x = root;
        int r = 0;
        while (x != null) {
            int cmp = key.compareTo(x.key);
            if (cmp < 0) {
                x = x.left;
            } else if (cmp > 0) {
                r += 1 + size(x.left);
                x = x.right;
            } else {
                r += size(x.left);
                break;
            }
        }
        return r;
    }

    public String select(int i) {
        if (i < 0 || i >= size()) return null;
        Node x = root;
        while (x != null) {
            int ls = size(x.left);
            if (i < ls) {
                x = x.left;
            } else if (i > ls) {
                i -= ls + 1;
                x = x.right;
            } else {
                return x.key;
            }
        }
        return null;
    }

    public int height() {
        return height(root);
    }

    private int height(Node x) {
        if (x == null) return -1;
        return 1 + Math.max(height(x.left), height(x.right));
    }

    public List<String> keys() {
        List<String> out = new ArrayList<>();
        collect(root, out);
        return out;
    }

    private void collect(Node x, List<String> out) {
        if (x == null) return;
        collect(x.left, out);
        out.add(x.key);
        collect(x.right, out);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BST st = new BST();
        StringBuilder out = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split("\\s+");
            switch (p[0]) {
                case "put":
                    st.put(p[1], Integer.parseInt(p[2]));
                    break;
                case "get": {
                    Integer v = st.get(p[1]);
                    out.append(v == null ? "null" : String.valueOf(v)).append('\n');
                    break;
                }
                case "delete":
                    st.delete(p[1]);
                    break;
                case "deleteMin":
                    st.deleteMin();
                    break;
                case "min": {
                    String k = st.min();
                    out.append(k == null ? "null" : k).append('\n');
                    break;
                }
                case "max": {
                    String k = st.max();
                    out.append(k == null ? "null" : k).append('\n');
                    break;
                }
                case "floor": {
                    String k = st.floor(p[1]);
                    out.append(k == null ? "null" : k).append('\n');
                    break;
                }
                case "ceiling": {
                    String k = st.ceiling(p[1]);
                    out.append(k == null ? "null" : k).append('\n');
                    break;
                }
                case "rank":
                    out.append(st.rank(p[1])).append('\n');
                    break;
                case "select": {
                    String k = st.select(Integer.parseInt(p[1]));
                    out.append(k == null ? "null" : k).append('\n');
                    break;
                }
                case "size":
                    out.append(st.size()).append('\n');
                    break;
                case "height":
                    out.append(st.height()).append('\n');
                    break;
                case "keys": {
                    List<String> ks = st.keys();
                    for (int i = 0; i < ks.size(); i++) {
                        if (i > 0) out.append(' ');
                        out.append(ks.get(i));
                    }
                    out.append('\n');
                    break;
                }
                default:
                    break;
            }
        }
        System.out.print(out);
    }
}
