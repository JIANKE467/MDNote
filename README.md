# MDNote--markdown编辑器

### 1.看名字可知这是一个markdown编辑器
### 2.目前只是个demo


## 目前实现功能
* 右边输md左边显示html
* 中间分割线支持移动
* 支持实时渲染
* 右侧支持自动滚动
* 支持输入自动换行  


## 技术栈
* 语言：Java
* UI：swing（javax.swing）
* 格式转换： com.vladsch.flexmark


## 主要类
* app：主程序
* MainPage：首页
* MarkdownRenderer：markdown转markdown AST再转HTML，最后负责套一个`<html><body>" + html + "</body></html>`