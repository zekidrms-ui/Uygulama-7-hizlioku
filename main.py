from android import activity
from android.runnable import run_on_ui_thread
from kivy.app import App
from kivy.uix.widget import Widget
from jnius import autoclass
import os

PythonActivity = autoclass('org.kivy.android.PythonActivity')
ZndWeb = autoclass('org.znd.ZndWeb')


class ZndApp(App):
    def build(self):
        activity.bind(on_activity_result=self.on_result)
        self.open_web()
        return Widget()

    @run_on_ui_thread
    def open_web(self):
        path = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'www', 'index.html')
        ZndWeb.open(PythonActivity.mActivity, 'file://' + path)

    def on_result(self, request, result, intent):
        ZndWeb.onResult(request, result, intent)

    def on_pause(self):
        return True


if __name__ == '__main__':
    ZndApp().run()
