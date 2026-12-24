// Android: windowless rendering only. The host app (JUCE in FOAM) owns the activity, input and clipboard and shows the
// frames it reads back from a windowless Canvas, so no visage window can be created here.
#include "windowing.h"

namespace visage {
  std::string readClipboardText() { return {}; }
  void setClipboardText(const std::string&) { }
  void setCursorStyle(MouseCursor) { }
  void setCursorVisible(bool) { }
  Point cursorPosition() { return {}; }
  void setCursorPosition(Point) { }
  void setCursorScreenPosition(Point) { }
  bool isMobileDevice() { return true; }
  void showMessageBox(std::string, std::string) { }
  float defaultDpiScale() { return 1.0f; }

  IBounds computeWindowBounds(const Dimension&, const Dimension&, const Dimension&, const Dimension&) {
    return {};
  }

  std::unique_ptr<Window> createWindow(const Dimension&, const Dimension&, const Dimension&,
                                       const Dimension&, Window::Decoration) {
    return nullptr;
  }

  std::unique_ptr<Window> createPluginWindow(const Dimension&, const Dimension&, void*) {
    return nullptr;
  }

  void closeApplication() { }
}
