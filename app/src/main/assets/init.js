var EventUtil = {
    addHandler: function (element, type, handler) {
        if (element.addEventListener) {
            element.addEventListener(type, handler, false);
        } else if (element.attachEvent) {
            element.attachEvent("on" + type, handler);
        } else {
            element["on" + type] = handler;
        }
    }
};

function changeetymatype(){
	id = "etyma_word";
	id1 = "etyma_detail";
	
	if(document.getElementById(id).style.display == "none") {
		document.getElementById(id).style.display = "block";
		document.getElementById(id1).style.display = "none";
	} else {
		document.getElementById(id).style.display = "none";
		document.getElementById(id1).style.display = "block";
	}
	
}

function setimage(content) {
	document.getElementById("word_image").src=content;
	document.getElementById("word_image").style.display = "block";
}

function setimageetymony(content) {
	document.getElementById("word_image_etymony").src=content;
	document.getElementById("word_image_etymony").style.display = "block";
}

function setNote(content){
	document.getElementById("notediv").innerHTML=content;
}

function init(){
	
	var enDivs = document.getElementsByClassName("div-en");
	var index = 0;
	var regExp = /<\/?[^>]+>/gi; 
	var regExp1 = /&[a-zA-Z]+;/gi;
	
	for(var i = 0; i < enDivs.length; i ++){
		var enDiv = enDivs.item(i);
		var paragraph = enDiv.dataset.paragraph;
		var html = "";
		var myHtml = enDiv.innerHTML;
		
		var codes = myHtml.match(regExp1);
		if(codes){
			for(var j = 0; j < codes.length; j ++){
				var code = codes[j];
				var temp = "$ 《" + code.substring(1, code.length - 1) + "》 $";
				myHtml = myHtml.replace(code, temp)
			}
			myHtml = myHtml.replace(/\$ 《/gi, "$ &");
			myHtml = myHtml.replace(/》 \$/gi, "; $");
		}
		
		var tags = myHtml.match(regExp);
		if(tags){
			for(var j = 0; j < tags.length; j ++){
				var tag = tags[j];
				var temp = "$ 《" + tag.substring(1, tag.length - 1) + "》 $";
				myHtml = myHtml.replace(tag, temp);
			}
			myHtml = myHtml.replace(/\$ 《/gi, "$ <");
			myHtml = myHtml.replace(/》 \$/gi, "> $");
			myHtml = myHtml.replace(/\$\s?\$/gi, "$");
		}
		var a = myHtml.split("$");
		for(var j = 0; j < a.length; j ++){
			var w = a[j];
			if(w.match(regExp) || w.match(regExp1)){
				html += w.replace(/(^\s*) | (\s*$)/g, "");
			} else {
				var ww = "";
				for(var k = 0; k < w.length + 1; k ++){
					var p = w.charAt(k - 1);
					var ch = w.charAt(k);
					var n = w.charAt(k + 1);
					if(ch.match(/[a-zA-Z]/) || (p.match(/[a-zA-Z]/) && n.match(/[a-zA-Z]/) && ch == "'")){
						ww += ch;
					} else {
						if(ww != ""){
							html += "<span class=\"split-word\" data-index=\""+index+"\" data-paragraph=\""+paragraph+"\" data-word=\"" + ww + "\">" + ww + "</span>";
							index ++;
							ww = "";
						}
						html += ch;
					}
				}
			}
		}
		html = html.replace(/\s{3}/gi, " ");
		enDiv.innerHTML = html;
	}

	var words = document.getElementsByClassName("split-word");
	var lastpos;
	for(var i = 0; i < words.length; i ++){
		EventUtil.addHandler(words.item(i), "click", function(e){
			
			words.item(lastpos).style.fontStyle = "normal";
			words.item(lastpos).style.textDecoration = "none";
			
			lastpos = this.dataset.index;
			this.style.fontStyle = "italic";
			//this.style.color = "#ffffff";
			this.style.textDecoration = "underline";
			
			var word = this.dataset.word;	// 单词
			var paragraph = this.dataset.paragraph;	// 段落

			window.ghosun_click.showTrunslateDialog(word,paragraph);
		 
		});
	} 
}
