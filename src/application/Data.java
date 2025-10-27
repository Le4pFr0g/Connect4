package application;

public class Data
{
	private int row, col;
	private char color;

	public int getRow()
	{
		return row;
	}

	public void setRow(int row)
	{
		this.row = row;
	}

	public int getCol()
	{
		return col;
	}

	public void setCol(int col)
	{
		this.col = col;
	}

	public char getColor()
	{
		return color;
	}

	public void setColor(char color)
	{
		this.color = color;
	}

	public Data(int row, int col, char color)
	{
		this.row = row;
		this.col = col;
		this.color = color;
	}

}