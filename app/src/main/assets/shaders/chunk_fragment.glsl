#version 300 es
precision mediump float;

// Inputs from vertex shader
in vec3 vColor;
in vec2 vTexCoord;
in vec3 vNormal;
in vec3 vFragPos;

// Uniforms
uniform sampler2D uTexture;
uniform bool uUseTexture;
uniform vec3 uLightDirection;
uniform vec3 uAmbientColor;
uniform float uAmbientStrength;

// Output color
out vec4 FragColor;

void main() {
    // Base color
    vec4 baseColor;
    if (uUseTexture) {
        baseColor = texture(uTexture, vTexCoord);
    } else {
        baseColor = vec4(vColor, 1.0);
    }
    
    // Simple directional lighting
    vec3 norm = normalize(vNormal);
    vec3 lightDir = normalize(uLightDirection);
    float diff = max(dot(norm, lightDir), 0.0);
    
    // Ambient + Diffuse
    vec3 ambient = uAmbientStrength * uAmbientColor;
    vec3 diffuse = diff * vec3(1.0, 1.0, 1.0);
    
    vec3 lighting = ambient + diffuse;
    
    FragColor = vec4(baseColor.rgb * lighting, baseColor.a);
}
