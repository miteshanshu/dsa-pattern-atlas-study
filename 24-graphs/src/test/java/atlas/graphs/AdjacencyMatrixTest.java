package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdjacencyMatrixTest {
    @Test
    void aNewTableHasNoEdges() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(3);
        assertEquals(3, matrix.vertexCount());
        assertEquals(0, matrix.edgeCount());
        assertFalse(matrix.hasEdge(0, 1));
        assertTrue(matrix.isSymmetric());
    }

    @Test
    void anUndirectedEdgeFillsBothCells() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(3);
        matrix.addUndirectedEdge(0, 1);
        assertTrue(matrix.hasEdge(0, 1));
        assertTrue(matrix.hasEdge(1, 0));
        assertEquals(2, matrix.edgeCount());
        assertEquals(1, matrix.outDegree(0));
        assertEquals(1, matrix.inDegree(0));
        assertTrue(matrix.isSymmetric());
    }

    @Test
    void aDirectedEdgeFillsOneCell() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(3);
        matrix.addEdge(0, 1);
        assertTrue(matrix.hasEdge(0, 1));
        assertFalse(matrix.hasEdge(1, 0));
        assertEquals(1, matrix.edgeCount());
        assertEquals(1, matrix.outDegree(0));
        assertEquals(0, matrix.inDegree(0));
        assertEquals(1, matrix.inDegree(1));
        assertFalse(matrix.isSymmetric());
    }

    @Test
    void aRepeatedEdgeIsTheSameEdge() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(3);
        matrix.addEdge(0, 1);
        matrix.addEdge(0, 1);
        assertEquals(1, matrix.edgeCount());
        matrix.addUndirectedEdge(0, 1);
        assertEquals(2, matrix.edgeCount());
        matrix.addUndirectedEdge(0, 1);
        assertEquals(2, matrix.edgeCount());
    }

    @Test
    void neighboursComeBackInOrder() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(4);
        matrix.addEdge(0, 3);
        matrix.addEdge(0, 1);
        assertEquals(List.of(1, 3), matrix.neighbours(0));
        assertEquals(2, matrix.outDegree(0));
    }

    @Test
    void aSelfLoopFillsItsOwnCell() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(2);
        matrix.addEdge(1, 1);
        assertTrue(matrix.hasEdge(1, 1));
        assertEquals(1, matrix.edgeCount());
        assertEquals(1, matrix.outDegree(1));
        assertEquals(1, matrix.inDegree(1));
    }

    @Test
    void aVertexOutsideTheTableIsRefused() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(2);
        assertThrows(IllegalArgumentException.class, () -> matrix.hasEdge(0, 2));
        assertThrows(IllegalArgumentException.class, () -> matrix.addEdge(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> new AdjacencyMatrix(0));
    }

    @Test
    void rowsAreACopy() {
        AdjacencyMatrix matrix = new AdjacencyMatrix(2);
        matrix.addEdge(0, 1);
        boolean[][] copy = matrix.rows();
        copy[0][1] = false;
        assertTrue(matrix.hasEdge(0, 1));
    }
}
