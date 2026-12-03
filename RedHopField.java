class RedHopField {
	public static void main(String args[]) {
		
		// 1 - Define patterns
		int[][] x1 = {{1, 1}, {1, 0}};
		int[][] x2 = {{0, 0}, {0, 1}};
		
		int n = x1.length * x1[0].length;

		int[] x1Rshp = new int[n];
		int[] x2Rshp = new int[n];
		
		// 2, 3 - Reshape and replace 0 with -1
		for (int i = 0; i < x1.length; i++) {			
			for (int j = 0; j < x1[i].length; j++) {

				int pos = i * x1[i].length + j;

				x1Rshp[pos] = (x1[i][j] == 0) ? -1 : x1[i][j];
				x2Rshp[pos] = (x2[i][j] == 0) ? -1 : x2[i][j];
			}
		}

		// 4, 5 - calculate outer products
		int x1tx1[][] = new int[n][n]; 
		int x2tx2[][] = new int[n][n]; 
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {

				x1tx1[i][j] = x1Rshp[i] * x1Rshp[j];
				x2tx2[i][j] = x2Rshp[i] * x2Rshp[j];
			}
		}

		// 6 - Add outer products
		int[][] W = new int[n][n];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				W[i][j] = x1tx1[i][j] + x2tx2[i][j];
			}
		}

		// 7 - Set main diagonal to zero
		for (int i = 0; i < n; i++) {
			W[i][i] = 0;
		}

		// Print weight matrix
		System.out.println("----- Weight matrix W -----");

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(W[i][j] + "\t");
			}
			System.out.println();
		}


		// 8 - Define input pattern
		int[] input = {1, -1, -1, 1};

		int[] result = new int[n];

		for (int i = 0; i < n; i++) {
			result[i] = input[i];
		}

		// 9 - Asynchronous pattern retrieval
		int maxIterations = 100;
		boolean converged = false;

		for (int iteration = 0; iteration < maxIterations; iteration++) {

			boolean changed = false;

			for (int i = 0; i < n; i++) {

				int net = 0;
				
				for (int j = 0; j < n; j++) {
					net += W[i][j] * result[j];
				}

				// 10 - Activation function
				int newValue = result[i];

				if (net > 0) {
					newValue = 1;
				} else if (net < 0) {
					newValue = -1;
				}

				if (newValue != result[i]) {
					result[i] = newValue;
					changed = true;
				}
			}

			// 11 - Check convergence
			if (!changed) {
				converged = true;
				System.out.println("Converged at iteration: " + (iteration + 1));
				break;
			}

		}

		if (!converged) {
			System.out.println("Maximum iteration reached.");
		}

		// 12 - Print recovered pattern
		System.out.println("----- Recovered pattern -----");

		for (int i = 0; i < n; i++) {
			System.out.println(result[i] + "\t");
		}

	}
}
 