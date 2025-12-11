package com.example.hellogroovy

import com.morpheusdata.core.Plugin

// NEW: Interface implementation to show contracts and design patterns


interface PluginFeatures {
    void displayWelcome()
    List<String> getAvailableFeatures()
    boolean isFeatureEnabled(String featureName)
}

class HelloGroovyPlugin extends Plugin implements PluginFeatures {

    // NEW: Static properties (shared across all instances)
    static final String PLUGIN_CATEGORY = "Utility"
    static int instanceCount = 0
    
    // NEW: Private properties with encapsulation
    private boolean debugMode = false
    private Date creationTime = new Date()

    // Simple variables - like storing information
    String pluginName = "Hello Groovy Plugin"
    String version = "1.0.0"
    String authorName = "Harshita Bansal"
    
    // NEW: Property with custom getter/setter (shows validation)
    private int _maxFeatures = 10
    
    int getMaxFeatures() {
        return _maxFeatures
    }
    
    void setMaxFeatures(int value) {
        if (value > 0 && value <= 50) {
            _maxFeatures = value
            println "✅ Max features set to: $value"
        } else {
            println "❌ Invalid max features value: $value (must be 1-50)"
        }
    }
    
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

        ]

    // NEW: Constructor with instance counting and setup
    HelloGroovyPlugin() {
        instanceCount++
        creationTime = new Date()
        debugMode = false
        println "🔧 Plugin instance #${instanceCount} created at ${creationTime.format('HH:mm:ss')}"
    }
    
    // NEW: Constructor with debug mode option
    HelloGroovyPlugin(boolean debug) {
        this() // Call default constructor first
        this.debugMode = debug
        if (debug) {
            println "🐛 Debug mode enabled for ${pluginName}"
        }
    }

    // Required method - gives plugin a unique identifier
    @Override
    String getCode() {
        return 'hello-groovy-plugin'
    }

    // Required method - returns the plugin name
    @Override
    String getName() {
        // Simple string combination
        return pluginName + " v" + version
    }

    // Required method - describes what the plugin does
    @Override
    String getDescription() {
        // Using Groovy's triple-quoted strings for multi-line text
        return """My first Morpheus plugin written in Groovy. 
               It demonstrates basic Groovy concepts and says hello!"""
    }

    // Required method - Author of the plugin
    @Override
    String getAuthor() {
        return authorName
    }

    // Plugin website method
    String getWebsite() {
        return 'https://example.com'
    }

    // This method runs when the plugin starts
    @Override
    void initialize() {
        println "=== Starting My First Groovy Plugin ==="
        
        // Call my methods to demonstrate different features
        sayHello()
        showPluginInfo()
        demonstrateFeatures()
        showGroovyBasics()
        
        // NEW: Demonstrate advanced features
        showAdvancedFeatures()
        
        println "=== Plugin Started Successfully! ==="
    }

    // NEW: Interface implementation methods
    @Override
    void displayWelcome() {
        println "\n--- Interface Implementation Demo ---"
        println "🎉 Welcome! This method comes from the PluginFeatures interface"
        println "📋 Available features: ${getAvailableFeatures().join(', ')}"
        println "🔧 Instance: #${instanceCount}, Created: ${creationTime.format('HH:mm:ss')}"
    }
    
    @Override
    List<String> getAvailableFeatures() {
        return features.clone() // Return safe copy to prevent external modification
    }
    
    @Override
    boolean isFeatureEnabled(String featureName) {
        return features.contains(featureName)
    }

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
        
        // Iterating list with index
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
        
        // 3. Groovy ranges 
        def range = 1..5  // Creates numbers 1, 2, 3, 4, 5
        println "Range 1 to 5: $range"
        
        // 4. Closures 
        def doubleNumber = { number -> number * 2 }
        println "Double of 5: ${doubleNumber(5)}"
        
        // 5. Transform lists using Groovy's collect method with closures
        def doubledNumbers = numbers.collect { it * 2 }
        println "Doubled numbers: $doubledNumbers"
        
        // 6. Groovy's find and findAll methods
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

    // NEW: Methods with explicit return types for better clarity and type safety
    
    /**
     * Get comprehensive plugin statistics
     * @return Map<String, Object> containing detailed plugin information
     */
    Map<String, Object> getPluginStatistics() {
        return [
            name: pluginName,
            version: version,
            author: authorName,
            instanceNumber: instanceCount,
            featureCount: features.size(),
            category: PLUGIN_CATEGORY,
            debugMode: debugMode,
            maxFeatures: getMaxFeatures(),
            createdAt: creationTime.format('yyyy-MM-dd HH:mm:ss')
        ]
    }
    
    /**
     * Validate plugin configuration
     * @return Boolean true if configuration is valid, false otherwise
     */
    Boolean isConfigurationValid() {
        return pluginName != null && 
               !pluginName.isEmpty() && 
               version != null && 
               !version.isEmpty() &&
               features.size() > 0 &&
               authorName != null &&
               !authorName.isEmpty()
    }
    
    /**
     * Get plugin uptime in milliseconds
     * @return Long milliseconds since plugin creation
     */
    Long getUptime() {
        return System.currentTimeMillis() - creationTime.time
    }
    
    /**
     * Get formatted uptime string
     * @return String human-readable uptime
     */
    String getFormattedUptime() {
        Long uptime = getUptime()
        Long seconds = uptime / 1000
        return "${seconds} seconds"
    }

    /**
     * Demonstrate all the advanced Groovy features
     */
    void showAdvancedFeatures() {
        println "\n🚀 === ADVANCED GROOVY FEATURES DEMO ==="
        
        // 1. Interface implementation demo
        displayWelcome()
        
        // 2. Property validation demo
        println "\n--- Property Validation Demo ---"
        println "Current max features: ${getMaxFeatures()}"
        println "Testing property validation:"
        setMaxFeatures(15)  // Valid
        setMaxFeatures(100) // Invalid - will show error
        
        // 3. Constructor tracking demo
        println "\n--- Constructor Tracking Demo ---"
        println "This is plugin instance #${instanceCount}"
        println "Created at: ${creationTime}"
        println "Debug mode: ${debugMode ? 'ON' : 'OFF'}"
        
        // 4. Explicit return types demo
        println "\n--- Explicit Return Types Demo ---"
        Map<String, Object> stats = getPluginStatistics()
        println "Plugin Statistics (Map<String, Object>):"
        stats.each { key, value ->
            println "  📊 ${key}: ${value}"
        }
        
        Boolean isValid = isConfigurationValid()
        println "Configuration valid (Boolean): ${isValid}"
        
        String uptime = getFormattedUptime()
        println "Plugin uptime (String): ${uptime}"
        
        // Test interface methods
        println "\nTesting interface methods:"
        println "Feature 'Say Hello' enabled: ${isFeatureEnabled('Say Hello')}"
        println "Available features: ${getAvailableFeatures()}"
    }

    /**
     * Demonstrate all the advanced Groovy features 
     Done for learning git and github only 
     */
    void showAdvancedFeatures() {
        println "\n🚀 === ADVANCED GROOVY FEATURES DEMO ==="
        
        // 1. Interface implementation demo
        displayWelcome()
        
        // 2. Property validation demo
        println "\n--- Property Validation Demo ---"
        println "Current max features: ${getMaxFeatures()}"
        println "Testing property validation:"
        setMaxFeatures(15)  // Valid
        setMaxFeatures(100) // Invalid - will show error
        
        // 3. Constructor tracking demo
        println "\n--- Constructor Tracking Demo ---"
        println "This is plugin instance #${instanceCount}"
        println "Created at: ${creationTime}"
        println "Debug mode: ${debugMode ? 'ON' : 'OFF'}"
        
        // 4. Explicit return types demo
        println "\n--- Explicit Return Types Demo ---"
        Map<String, Object> stats = getPluginStatistics()
        println "Plugin Statistics (Map<String, Object>):"
        stats.each { key, value ->
            println "  📊 ${key}: ${value}"
        }
        
        Boolean isValid = isConfigurationValid()
        println "Configuration valid (Boolean): ${isValid}"
        
        String uptime = getFormattedUptime()
        println "Plugin uptime (String): ${uptime}"
        
        // Test interface methods
        println "\nTesting interface methods:"
        println "Feature 'Say Hello' enabled: ${isFeatureEnabled('Say Hello')}"
        println "Available features: ${getAvailableFeatures()}"
        
        // ADD THIS LINE HERE:
        demonstrateSafeNavigation()
    }
    // ADD THE NEW METHOD HERE (after showAdvancedFeatures, before onDestroy):
    /**
     * NEW: Demonstrate safe navigation and elvis operator
     */
    void demonstrateSafeNavigation() {
        println "\n--- Safe Navigation & Elvis Operator Demo ---"
        
        // Safe navigation operator (?.)
        String nullString = null
        println "Safe length of null: ${nullString?.length()}"  // Won't crash!
        
        // Elvis operator (?:)
        String name = nullString ?: "Default Name"
        println "Name with elvis operator: ${name}"
        
        // Method chaining example
        def result = (1..10)
            .findAll { it % 2 == 0 }    // Find evens
            .collect { it * it }         // Square them
            .sum()                       // Sum
        
        println "Chained result: ${result}"
    }
    
    // This method runs when the plugin stops
    @Override
    void onDestroy() {
        println "\n=== Stopping My Plugin ==="
        
        // Simple cleanup message using Groovy string interpolation
        println "Thank you for using $pluginName"
        println "Version: $version"
        println "Goodbye from Groovy! 👋"
        
        println "=== Plugin Stopped Successfully ==="
    }
}