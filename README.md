# My First Morpheus Plugin - Hello from Groovy! 👋

This is my first Morpheus plugin written in Groovy language. It's a simple "Hello World" style plugin that demonstrates basic Groovy programming concepts.

## 🎯 What This Plugin Does

When the plugin starts, it prints:
```
**********************
HELLO FROM GROOVY!
**********************
```

And shows information about:
- Plugin details (name, version, author)
- Basic Groovy features like lists and loops
- Simple string operations
- How to work with maps and data

## 📁 Project Files

```
simpleplugin/
├── src/main/groovy/com/example/hellogroovy/
│   └── HelloGroovyPlugin.groovy      # Main plugin code
├── src/main/resources/
│   └── plugin.properties             # Settings file
├── plugin.yml                        # Plugin information
├── build.gradle                      # Build instructions
└── README.md                         # This file
```

## 🔧 Files Explained

- **`HelloGroovyPlugin.groovy`** - The main code that does the work
- **`plugin.yml`** - Tells Morpheus about my plugin (like an ID card)
- **`build.gradle`** - Instructions for building the plugin
- **`plugin.properties`** - Settings that can be changed easily

## 🚀 Groovy Features I Learned

1. **Variables and Strings**
   ```groovy
   String greeting = "Hello from Groovy!"
   String loud = greeting.toUpperCase()
   ```

2. **Lists (Arrays)**
   ```groovy
   List<String> features = ["Say Hello", "Show Info", "Use Loops"]
   ```

3. **Maps (Like Dictionaries)**
   ```groovy
   Map<String, String> info = [
       "name": "Hello Plugin",
       "language": "Groovy"
   ]
   ```

4. **Simple Loops**
   ```groovy
   for (int i = 0; i < features.size(); i++) {
       println (i + 1) + ". " + features[i]
   }
   ```

5. **String Interpolation**
   ```groovy
   String message = "This plugin has ${features.size()} features"
   ```

## 🎓 How I Built This

1. **Started Simple** - Just basic "Hello World" functionality
2. **Added Variables** - Store plugin name, version, etc.
3. **Added Lists** - Show what the plugin can do
4. **Added Loops** - Go through lists and display items
5. **Added Methods** - Organize code into separate functions
6. **Added Comments** - Explain what each part does

## � What I Learned

- How to structure a Morpheus plugin
- Basic Groovy syntax and features
- How to organize code with methods
- How to work with lists and maps
- String operations and formatting
- File organization and build systems

## � How to Build

1. Open terminal in the project folder
2. Run: `./gradlew build` (or `gradlew.bat build` on Windows)
3. The plugin JAR will be created in `build/libs/` folder

## 💡 Next Steps

Things I could add to make it better:
- Read settings from the properties file
- Add more Groovy features like closures
- Create additional helper methods
- Add error handling
- Make it interactive

## � What My Team Will See

This plugin shows that I can:
- Write clean, readable code
- Follow proper file organization
- Use basic programming concepts
- Document my work clearly
- Learn new programming languages (Groovy)
- Understand plugin architecture

---

**Author:** Harshita Bansal  
**Created:** October 2025  
**Purpose:** Learning Groovy and Morpheus plugin development

*This is my first step into the world of Groovy programming!* 🚀