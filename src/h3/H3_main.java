package h3;

public class H3_main {
	public static void main(String[] args) {
		int[] [] einheiten = {{50000, 20000, 10000, 5000, 2000, 1000, 500, 
			                  200, 100, 50, 20, 10, 5, 2, 1}, {0,0,0,0,0,
			                	  0,0,0,0,0,0,0,0,0,0}};
		int input = 6279;
		int output = 0;
		
		do {
			output += 50000;
			einheiten[1] [0]++;
		} while (input > output);
		if (output > input ) {
			output -= 50000;
			einheiten[1] [0]--;
		}
		do {
			output += 20000;
			einheiten[1] [1]++;
		} while (input > output);
		if (output > input ) {
			output -= 20000;
			einheiten[1] [1]--;
		}
		do {
			output += 10000;
			einheiten[1] [2]++;
		} while (input > output);
		if (output > input ) {
			output -= 10000;
			einheiten[1] [2]--;
		}
		do {
			output += 5000;
			einheiten[1] [3]++;
		} while (input > output);
		if (output > input ) {
			output -= 5000;
			einheiten[1] [3]--;
		}
		do {
			output += 2000;
			einheiten[1] [4]++;
		} while (input > output);
		if (output > input ) {
			output -= 2000;
			einheiten[1] [4]--;
		}
		do {
			output += 1000;
			einheiten[1] [5]++;
		} while (input > output);
		if (output > input ) {
			output -= 1000;
			einheiten[1] [5]--;
		}
		do {
			output += 500;
			einheiten[1] [6]++;
		} while (input > output);
		if (output > input ) {
			output -= 500;
			einheiten[1] [6]--;
		}
		do {
			output += 200;
			einheiten[1] [7]++;
		} while (input > output);
		if (output > input ) {
			output -= 200;
			einheiten[1] [7]--;
		}
		do {
			output += 100;
			einheiten[1] [8]++;
		} while (input > output);
		if (output > input ) {
			output -= 100;
			einheiten[1] [8]--;
		}
		do {
			output += 50;
			einheiten[1] [9]++;
		} while (input > output);
		if (output > input ) {
			output -= 50;
			einheiten[1] [9]--;
		}
		do {
			output += 20;
			einheiten[1] [10]++;
		} while (input > output);
		if (output > input ) {
			output -= 20;
			einheiten[1] [10]--;
		}
		do {
			output += 10;
			einheiten[1] [11]++;
		} while (input > output);
		if (output > input ) {
			output -= 10;
			einheiten[1] [11]--;
		}
		do {
			output += 5;
			einheiten[1] [12]++;
		} while (input > output);
		if (output > input ) {
			output -= 5;
			einheiten[1] [12]--;
		}
		do {
			output += 2;
			einheiten[1] [13]++;
		} while (input > output);
		if (output > input ) {
			output -= 2;
			einheiten[1] [13]--;
		}
		do {
			output += 1;
			einheiten[1] [14]++;
		} while (input > output);
		if (output > input ) {
			output -= 1;
			einheiten[1] [14]--;
		}

		System.out.println("input = " + input);
		System.out.println("output = " + output);
		System.out.println(einheiten[1][0]);
		System.out.println(einheiten[1][1]);
		System.out.println(einheiten[1][2]);
		System.out.println(einheiten[1][3]);
		System.out.println(einheiten[1][4]);
		System.out.println(einheiten[1][5]);
		System.out.println(einheiten[1][6]);
		System.out.println(einheiten[1][7]);
		System.out.println(einheiten[1][8]);
		System.out.println(einheiten[1][9]);
		System.out.println(einheiten[1][10]);
		System.out.println(einheiten[1][11]);
		System.out.println(einheiten[1][12]);
		System.out.println(einheiten[1][13]);
		System.out.println(einheiten[1][14]);
	}
}