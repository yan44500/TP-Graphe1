package org.insa.graphs.algorithm.shortestpath;

public class DijkstraAlgorithm extends ShortestPathAlgorithm {

    public DijkstraAlgorithm(ShortestPathData data) {
        super(data) ;
    }

    @Override
    protected ShortestPathSolution doRun() {
        // First step: get data from the input problem.
        // The getInputData method is inherited from parent class ShortestPathAlgorithm
        final ShortestPathData data = getInputData() ;
        
        ShortestPathSolution solution = null;

        //
        // TODO:
        //


        

        // When the algorithm terminates, return the solution that has been found.
        return solution ;
    }

}
