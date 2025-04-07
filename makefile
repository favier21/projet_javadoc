make: 
	@javac src/*.java src/*.java -d build
	@java -cp "./:./build" main