#version 330

in vec2 vertex;
in vec2 textureCoords;

out vec2 pass_textureCoords;

uniform vec2 displayResolution;
uniform vec2 position;

void main(void){
	vec2 scale = vec2(0.2, 0.2);
	vec2 finalVertex = vec2(2 * (vertex.x / displayResolution.x) - 1, -2 * (vertex.y / displayResolution.y) + 1);
	vec2 finalPosition = vec2(2 * (position.x / displayResolution.x), -2 * (position.y / displayResolution.y));
	gl_Position = vec4(finalVertex + finalPosition, 0.0, 1.0);
	pass_textureCoords = textureCoords;
}