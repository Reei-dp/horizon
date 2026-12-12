#version 330

in vec2 pass_textureCoords;

out vec4 out_Color;

uniform vec4 color;
uniform sampler2D fontAtlas;

uniform float width;
uniform float edge;

uniform float borderWidth;
uniform float borderEdge;

uniform vec2 offset;

uniform vec3 outlineColor;

void main(void){
	float distance = 1.0 - texture(fontAtlas, pass_textureCoords).a;
	float alpha = 1.0 - smoothstep(width, width + edge, distance);

	float distance2 = 1.0 - texture(fontAtlas, pass_textureCoords + offset).a;
	float outlineAlpha = 1.0 - smoothstep(width + borderWidth, width + borderWidth + borderEdge, distance2);

	float overallAlpha = alpha + (1.0 - alpha) * outlineAlpha;
	vec4 overallColor = mix(vec4(outlineColor, 1.0), color, alpha / overallAlpha);

	out_Color = vec4(overallColor.rgb, color.a * overallAlpha);
}