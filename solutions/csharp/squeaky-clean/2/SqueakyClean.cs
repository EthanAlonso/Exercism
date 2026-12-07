public static class Identifier
{
    public static string Clean(string identifier)
    {
        int i = 0;
        foreach (char c in identifier)
        {
            if (c >= 'α' && c <= 'ω' || char.IsNumber(c))
            {
                identifier = identifier.Replace(c.ToString(), "")   ;
            } else if (i == 1)
            {
                identifier = identifier.Replace("-" + c, char.ToUpper(c).ToString());
                i = 0;
            } else if (c == ' ')
            {
                identifier = identifier.Replace(" ", "_");
            } else if (char.IsControl(c))
            {
                identifier = identifier.Replace(c.ToString(), "CTRL");
            } else if (c == '-')
            {
                i = 1;
            } else if (!char.IsLetter(c) && !char.IsSymbol(c))
            {
                identifier = identifier.Replace(c.ToString(), "");
            } else if (char.IsSymbol(c))
            {
                identifier = identifier.Replace(c.ToString(), "");
            }
        }
        return identifier.TrimEnd('-');
    }
}
