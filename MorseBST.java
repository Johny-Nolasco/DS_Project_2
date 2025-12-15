public class MorseBST {
    private static class Node {
        char data;
        Node left;
        Node right;
        
        Node(char data) {
            this.data = data;
        }
    }

    // Root node of the Morse code binary search tree.
    // It does not hold any character data itself.
    private static final Node signalNode = new Node('\0');


    private static final Node A = new Node('A');
    private static final Node B = new Node('B');
    private static final Node C = new Node('C');
    private static final Node D = new Node('D');
    private static final Node E = new Node('E');
    private static final Node F = new Node('F');
    private static final Node G = new Node('G');
    private static final Node H = new Node('H');
    private static final Node I = new Node('I');
    private static final Node J = new Node('J');
    private static final Node K = new Node('K');
    private static final Node L = new Node('L');
    private static final Node M = new Node('M');
    private static final Node N = new Node('N');
    private static final Node O = new Node('O');
    private static final Node P = new Node('P');
    private static final Node Q = new Node('Q');
    private static final Node R = new Node('R');
    private static final Node S = new Node('S');
    private static final Node T = new Node('T');
    private static final Node U = new Node('U');
    private static final Node V = new Node('V');
    private static final Node W = new Node('W');
    private static final Node X = new Node('X');
    private static final Node Y = new Node('Y');
    private static final Node Z = new Node('Z');
    
    // Manually Constructed Morse Code Tree
    static {
            // Root: Level 0
            // Level 1
            signalNode.left = E;
            signalNode.right = T;
    
            // Level 2
            E.left = I;
            E.right = A;
            
            T.left = N;
            T.right = M;
    
            // Level 3
            I.left = S;
            I.right = U;
            
            A.left = R;
            A.right = W;
            
            N.left = D;
            N.right = K;
            
            M.left = G;
            M.right = O;
    
            // Level 4
            S.left = H;
            S.right = V;
            
            U.left = F;
            U.right = null;
            
            R.left = L;
            R.right = null;
            
            W.left = P;
            W.right = J;
            
            D.left = B;
            D.right = X;
            
            K.left = C;
            K.right = Y;
            
            G.left = Z;
            G.right = Q;
        }

    public static char decode(String morseLetter) {
        Node current = signalNode;
        for (char bit : morseLetter.toCharArray()) {
            current = (bit == '•' || bit == '.') ? current.left : current.right;
            // If the Morse code is invalid and does not map to any letter
            // This shouldn't happen due to prior validation, but just in case
            if (current == null) return '?';
        }
        return current.data;
    }
}
