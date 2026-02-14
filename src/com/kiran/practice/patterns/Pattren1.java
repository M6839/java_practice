package com.kiran.practice.patterns;

public class Pattren1 {
	public static void main(String[] args) {
		int n=5;
		
		//--------------------pattern1-----------------
		/*        *  
                  * *  
                  * * *  
                  * * * *  
                  * * * * *       */
		System.out.println("Pattern 1\n");
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println(" ");
		}
		//--------------------pattern2-----------------
		System.out.println("\n\nPattern 2\n");
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println(" ");
		}
		//--------------------pattern3-----------------
		System.out.println("\n\nPattern 3\n");
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println(" ");
		}
		for(int i=n-1;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println(" ");
		}
		//--------------------pattern4-----------------
				System.out.println("\n\nPattern 4\n");
				for(int i=1;i<=n;i++) {
					for(int j=1;j<=n;j++) {
						if(i+j>n) {
							System.out.print("*");
						}
						else {
							System.out.print(" ");
						}
						
					}
					System.out.println(" ");
				}
				
				//--------------------pattern5-----------------
				System.out.println("\n\nPattern 5\n");
				for(int i=1;i<=5;i++) {
					for(int j=1;j<=5;j++) {
						if(i==1 || i==5 || j==1 || j==5) {
							System.out.print("* ");
						}
						else {
							System.out.print("  ");
						}
						
					}
					System.out.println();
				}
				
				//------------------pattern-6----------------------------
				System.out.println("\n\npattern-6\n");
				for(int i=1;i<=n;i++) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println();
				}
				
				//------------------pattern-7----------------------------
				System.out.println("\n\npattern-7\n");
				for(int i=n;i>=1;i--) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println();
				}
				//------------------pattern-8----------------------------
				System.out.println("\n\npattern-8\n");
				for(int i=1;i<=n;i++) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println();
				}
				for(int i=n-1;i>=1;i--) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println();
				}
				//------------------pattern-9---------------
				System.out.println("\n\npattern-9\n");
				for(int i=n;i>=1;i--) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println( );
				}
				for(int i=2;i<=n;i++) {
					for(int j=1;j<=n-i;j++) {
						System.out.print(" ");
					}
					for(int k=1;k<=2*i-1;k++) {
						System.out.print("*");
					}
					System.out.println( );
				}
				
				//----------pattern-10----------------
				System.out.println("\n\npattern-10 right angle triangle\n");
				
				for(int i=1;i<=n;i++) {
					for(int j=1;j<=i;j++) {
						if(j==1 || i==j || i==n) {
							System.out.print("* ");
						}
						else {
							System.out.print("  ");
						}
					}
					System.out.println();
				}
				
				//----------------------pattern-11---------------------
				System.out.println("\n\npattern-11 triangle\n");
				for (int i = 1; i <= n; i++) {

		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1 || i == n) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }

				//----------------------pattern-12---------------------
				System.out.println("\n\npattern-12 inverted triangle\n");
				for (int i = n; i >=1; i--) {
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1 || i == n) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }
				//----------------------pattern-13-----------------
				System.out.println("\n\npattern-11 inverted right angle triangle\n");
				
				for(int i=n;i>=1;i--) {
					for(int j=1;j<=i;j++) {
						if(j==1 || i==j || i==n) {
							System.out.print("* ");
						}
						else {
							System.out.print("  ");
						}
					}
					System.out.println();
				}
				
				//---------------pattern-14----------
				System.out.println("\n\npattern-14\n");
				
				for (int i = n; i >=1; i--) {
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1 || i == n) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }
				for (int i = 2; i <=n; i++) {
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1 || i == n) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }
				
				//---------------pattern-15----------
				System.out.println("\n\npattern-15\n");
				
				for (int i = n; i >=1; i--) {
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }
				for (int i = 2; i <=n; i++) {
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print(" ");
		            }

		            for (int j = 1; j <= 2 * i - 1; j++) {

		                if (j == 1 || j == 2 * i - 1) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }

		            }
		            System.out.println();
		        }
				
				
	} 

}
