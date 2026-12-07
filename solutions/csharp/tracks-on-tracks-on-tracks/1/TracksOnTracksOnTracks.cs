public static class Languages
{
    public static List<string> NewList()
    {
        var newList = new List<string>(); 
        return newList;
    }

    public static List<string> GetExistingLanguages()
    {
        var languages = new List<string>();
        languages.Add("C#");
        languages.Add("Clojure");
        languages.Add("Elm");
        return languages;
    }

    public static List<string> AddLanguage(List<string> languages, string language)
    {
        languages.Add(language);
        return languages;
    }

    public static int CountLanguages(List<string> languages)
    {
        return languages.Count;
    }

    public static bool HasLanguage(List<string> languages, string language)
    {
        return languages.Contains(language);
    }

    public static List<string> ReverseList(List<string> languages)
    {
        languages.Reverse();
        return languages;
    }

    public static bool IsExciting(List<string> languages)
    {
        if (languages.Count == 0) {
            return false;
        }
        if (languages[0] == "C#" || languages.Count > 1 && languages.Count <= 3 && languages[1] == "C#") {
            return true;
        }
        return false;
    }

    public static List<string> RemoveLanguage(List<string> languages, string language)
    {
        languages.Remove(language);
        return languages;
    }

    public static bool IsUnique(List<string> languages)
    {
        var sorted = new List<string>(languages);
        sorted.Sort();
        int i = 0;
        while (i < sorted.Count-1) {
            string languageCheck = sorted[i];
            if (languageCheck == sorted[i+1]) {
                return false;
            }
            i++;
        }
        return true;
    }
}
