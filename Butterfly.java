class Butterfly {
	public static void main(String args[]){
		for (int i = 1; i <= 7; i++)
		{
			for (int j = 1; j <= 7; j++)
			{
				if (i <= 4)
				{
					if (j <= i || j > (7-i))
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}
				if (i > 4)
				{
					if (j <= (7-i+1) || j >= i)
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}
			}
			System.out.println();
		}
		
	}
}
