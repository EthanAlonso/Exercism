public static class Identifier
{
    public static string Clean(string identifier)
    {
        int i = 0;
        foreach (char c in identifier)
        {
            if (c >= 'α' && c <= 'ω')
            {
                identifier = identifier.Replace(c.ToString(), "")   ;
            } else if (i == 1)
            {
                identifier = identifier.Replace(c.ToString(), c.ToString().ToUpper());
                i = 0;
            } else if (char.IsNumber(c) && c != '0')
            {
                identifier = identifier.Replace(c.ToString(), "");
            } else if (c == ' ')
            {
                identifier = identifier.Replace(" ", "_");
            } else if (c == '\0')
            {
                identifier = identifier.Replace("\0", "CTRL");
            } else if (c == '-')
            {
                identifier = identifier.Replace("-", "");
                i++;
            } else if (!char.IsLetter(c) && !char.IsSymbol(c))
            {
                identifier = identifier.Replace(c.ToString(), "");
            }
        }
        return identifier;
    }
}
