make: 
	@javac src/*.java src/model/*.java src/control/*.java src/view/*.java -d build
	@java -cp "./:./build" main