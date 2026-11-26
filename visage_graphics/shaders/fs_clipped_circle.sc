$input v_coordinates, v_dimensions, v_shader_values, v_shader_values1, v_position, v_gradient_pos, v_gradient_pos2, v_gradient_texture_pos

#include <shader_include.sh>

SAMPLER2D(s_gradient, 0);

uniform vec4 u_origin_flip;

// A circle, soft circle or ring (as fs_circle) seen only inside a clip circle: v_shader_values.zw is the clip
// centre relative to this shape's own centre, v_shader_values1.x its radius, in pixels. The clip edge is
// anti-aliased over one pixel.
void main() {
  gl_FragColor = gradient(s_gradient, v_gradient_texture_pos, v_gradient_pos, v_gradient_pos2, v_position);
  float shape = circle(v_coordinates, v_dimensions.x, v_shader_values.x, v_shader_values.y);
  vec2 from_centre = v_coordinates * v_dimensions * 0.5;
  vec2 clip_centre = v_shader_values.zw * vec2(1.0, u_origin_flip.x);
  float inside = clamp(v_shader_values1.x - length(from_centre - clip_centre) + 0.5, 0.0, 1.0);
  gl_FragColor.a = gl_FragColor.a * shape * inside;
}
