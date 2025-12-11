class HelloGroovyPluginDemo {

    // Simple variables - like storing information
    String pluginName = "Hello Groovy Plugin"
    String version = "1.0.0"
    String authorName = "Harshita Bansal"
    
    // A list of things my plugin can do
    List<String> features = [
        "Say Hello",
        "Show Plugin Info", 
        "Demonstrate Lists",
        "Use Simple Loops",
        "Show Groovy Basics"
    ]
    
    // Simple map (like a dictionary) with plugin information
    Map<String, String> pluginInfo = [
        "name": "Hello Groovy Plugin",
        "language": "Groovy",
        "difficulty": "Beginner",
        "purpose": "Learning"
    ]

    // Returns the plugin code
    String getCode() {
        return 'hello-groovy-plugin'
    }

    // Returns the plugin name
    String getName() {
        // Simple string combination
        return pluginName + " v" + version
    }

    // Describes what the plugin does
    String getDescription() {
        // Using Groovy's triple-quoted strings for multi-line text
        return """My first Morpheus plugin written in Groovy. 
               It demonstrates basic Groovy concepts and says hello!"""
    }

    // Who made this plugin
    String getAuthor() {
        return authorName
    }

    // Plugin website
    String getWebsite() {
        return 'https://example.com'
    }

    // This method runs when the plugin starts
    void initialize() {
        println "=== Starting My First Groovy Plugin ==="
        
        // Call methods to demonstrate different features
        sayHello()
        showPluginInfo()
        demonstrateFeatures()
        showGroovyBasics()
        
    }

    /**
     * Main hello function - the core purpose of my plugin
     */
    void sayHello() {
        // Create a greeting message using Groovy string interpolation
        def greeting = "Hello from Groovy!"
        
        // Make it uppercase for emphasis
        def loudGreeting = greeting.toUpperCase()
        
        def stars = "*" * 22  // Groovy's string multiplication!
        
        // Groovy string interpolation
        println stars
        println loudGreeting
        println stars
        
        // Show some basic info with string interpolation
        println "Plugin: $pluginName"
        println "Version: $version"
        println "Author: $authorName"
    }

    /**
     * Show information about plugin
     */
    void showPluginInfo() {
        println "\n--- Plugin Information ---"
        
        // Map is used 
        pluginInfo.each { key, value ->
            println "${key.capitalize()}: $value"
        }
    }

    /**
     * Show what features plugin has
     */
    void demonstrateFeatures() {
        println "\n--- What My Plugin Can Do ---"
        
        // Iterate list with index
        features.eachWithIndex { feature, index ->
            println "${index + 1}. $feature"
        }
    }

    /**
     * Demonstrate some basic Groovy language features
     */
    void showGroovyBasics() {
        println "\n--- Basic Groovy Features Demo ---"
        
        // 1. String interpolation (putting variables in strings)
        def demoMessage = "This plugin has ${features.size()} features"
        println "String Interpolation: $demoMessage"
        
        // 2. Groovy list operations 
        def numbers = [1, 2, 3, 4, 5]
        println "Numbers list: $numbers"
        println "First number: ${numbers[0]}"
        println "Last number: ${numbers[-1]}"  // Groovy can use negative indexes!
        
        // 3. Groovy ranges - simple and elegant
        def range = 1..5  // Creates numbers 1, 2, 3, 4, 5
        println "Range 1 to 5: $range"
        
        // 4. Closures (like small functions) - pure Groovy power!
        def doubleNumber = { number -> number * 2 }
        println "Double of 5: ${doubleNumber(5)}"
        
        // 5. Transform lists using Groovy's collect method with closures
        def doubledNumbers = numbers.collect { it * 2 }
        println "Doubled numbers: $doubledNumbers"
        
        // 6. Groovy's powerful find and findAll methods
        def evenNumbers = numbers.findAll { it % 2 == 0 }
        println "Even numbers: $evenNumbers"
    }

    /**
     * Simple method to create different types of greetings using Groovy features
     */
    String createGreeting(String name, String style) {
        // Groovy's switch statement with string interpolation
        switch (style) {
            case "formal": return "Good day, $name!"
            case "casual": return "Hey $name!"
            default: return "Hello $name!"
        }
    }

    /**
     * Demonstrate working with simple data
     */
    void workWithData() {
        println "\n--- Working with Simple Data ---"
        
        // Create some sample data
        List<String> names = ["Alice", "Bob", "Charlie"]
        
        // Process each name using Groovy's elegant each method
        names.each { name ->
            String formalGreeting = createGreeting(name, "formal")
            String casualGreeting = createGreeting(name, "casual")
            
            println "Formal: $formalGreeting"
            println "Casual: $casualGreeting"
            println "---"
        }
    }

    // This method runs when the plugin stops
    void onDestroy() {
        
        // Simple cleanup message using Groovy string interpolation
        println "Thank you for using $pluginName"
        println "Version: $version"
        println "Goodbye from Groovy!"
        
        println "\n=== Stopping My Plugin ==="
    }
}

// Main execution - this runs the plugin demo
println "HELLO GROOVY PLUGIN DEMONSTRATION"
println "=" * 50

// Create plugin instance
def plugin = new HelloGroovyPluginDemo()

// Show plugin details
println "Plugin Information:"
println "- Code: ${plugin.getCode()}"
println "- Name: ${plugin.getName()}"
println "- Author: ${plugin.getAuthor()}"
println "- Description: ${plugin.getDescription()}"
println "- Website: ${plugin.getWebsite()}"

println "\n" + "=" * 50
println "MAIN PLUGIN OUTPUT:"
println "=" * 50

// Run the plugin
plugin.initialize()

println "\n" + "=" * 50
println "ADDITIONAL FEATURES:"
println "=" * 50

// Test additional features
plugin.workWithData()

// Test greeting methods
println "\nCustom Greeting Examples:"
println "- ${plugin.createGreeting('Team Lead', 'formal')}"
println "- ${plugin.createGreeting('Colleague', 'casual')}"
println "- ${plugin.createGreeting('Everyone', 'normal')}"

println "\n" + "=" * 50
println "PLUGIN SHUTDOWN:"
println "=" * 50

// Test shutdown
plugin.onDestroy()

println "\nPLUGIN DEMONSTRATION COMPLETED!"
