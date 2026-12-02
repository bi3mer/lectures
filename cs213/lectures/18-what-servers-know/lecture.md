---
marp: true
theme: lecture
paginate: true
---

<style>
.caption { font-size: 20px; color: var(--secondary); }
.small-table table { font-size: 0.8em; }
/* The request on "More Than an Address" has one long header line. */
.small-code pre { font-size: 0.7em; }
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# What the Server Knows About You

Colan Biemer

---

## Free

Facebook and Instagram cost nothing to use. In 2025, Meta, the company that owns them, made $201 billion. $196 billion of it, 97.6%, came from ads [[1]](#36).

What are advertisers paying for?

---

# One Request

---

## More Than an Address

<p class="caption">Clicking a Google result for Wikipedia's Cat page</p>

<div class="small-code">

```text
GET /wiki/Cat HTTP/1.1
Host: en.wikipedia.org
User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:145.0) Gecko/20100101 Firefox/145.0
Accept-Language: en-US,en;q=0.5
Referer: https://www.google.com/
Cookie: session=8f3a9c2e
```

</div>

- The first line is the [request](../17-history-of-servers/lecture.html#25): get the page at `/wiki/Cat`.
- Each line after is a **header**: a label the browser adds on its own.

---

## What the Headers Say

<div class="small-table">
<center>

| Header            | Tells the server                                     |
| ----------------- | ---------------------------------------------------- |
| `Host`            | which site you want                                  |
| `User-Agent`      | your browser, its version, and your operating system |
| `Accept-Language` | the languages your browser is set to                 |
| [`Referer`](#34)  | the site you were on when you clicked                |
| `Cookie`          | what this site handed your browser last time         |

</center>
</div>

Every request also comes from an [IP address](../17-history-of-servers/lecture.html#19), so the response knows where to go. An IP address gives away roughly where you are, often the city.

---

## What Does the Server Do With This Data?

A server writes down each request as one line in a **log**. A typical line holds:

<div class="small-table">
<center>

| Piece                                 | Means              |
| ------------------------------------- | ------------------ |
| `203.0.113.7`                         | your IP address    |
| `[28/Nov/2026:15:15:02 -0500]`        | when               |
| `"GET /search?q=running+shoes ..."`   | what you asked for |
| `200`                                 | the status code    |
| `"https://shoes.example/"`            | the `Referer`      |
| `"Mozilla/5.0 (Windows NT 10.0; ..."` | the `User-Agent`   |

</center>
</div>

What you type in a search box goes in the [query string](../13-js-forms-dom/lecture.html#23), so it goes in the log.

---

# What Could Go Wrong?

---

## 2006: AOL Shares Its Searches

![bg right:35%](examples/images/aol-cds.jpg)

On August 4, 2006, AOL's research team put a file online: 20 million searches, typed by over 650,000 AOL users over three months [[3]](#36).

The goal, its README said, was to give researchers "real query log data that is based on real users" [[4]](#36). Each user's name was swapped for a number [[3]](#36).

<span class="credit">Photo: AOL trial CDs from the late 1990s and early 2000s, by [Jeran Renz](https://commons.wikimedia.org/wiki/File:AOL_promotional_CDs_in_Canada.jpg), CC0</span>

---

## Were Numbers Enough to Hide Who Searched?

<p class="caption">A few of user No. 4417749's searches</p>

<div class="small-table">
<center>

| AnonID    | Query                                                         |
| --------- | ------------------------------------------------------------- |
| `4417749` | numb fingers                                                  |
| `4417749` | 60 single men                                                 |
| `4417749` | dog that urinates on everything                               |
| `4417749` | landscapers in lilburn ga                                     |
| `4417749` | homes sold in shadow lake subdivision gwinnett county georgia |

</center>
</div>

Reporters at _The New York Times_ matched clues like these to phone book listings [[3, 5]](#36).

---

## User No. 4417749

![bg right:35%](examples/images/thelma-arnold.jpg)

Five days after the release, with her permission, the _Times_ printed her name: Thelma Arnold, a 62-year-old widow in Lilburn, Georgia [[3]](#36).

When a reporter read her part of the list, she said: "Those are my searches" [[5]](#36).

<span class="credit">Photo: Thelma Arnold in 2006, © [_The New York Times_](https://www.nytimes.com/2006/08/09/technology/09aol.html)</span>

---

## Fallout

- AOL took the file down on August 7, but it had already been copied all over the internet [[3]](#36).
- AOL apologized and called the release a mistake [[3]](#36).
- On August 21, its chief technology officer, Maureen Govern, resigned. Reports said the researcher who released the file and his boss were fired [[3]](#36).
- In September, AOL users sued [[3]](#36).

---

# Remembering You

---

## How Does a Server Know It's You Again?

Each request stands on its own: nothing in it says it came from the same person as the last one.

Add shoes to a cart, click **Checkout**, and the server sees two strangers.

---

## 1994: The Cookie

![bg right:35%](examples/images/lou-montulli.jpg)

In 1994, Lou Montulli at Netscape was building an online store for MCI, a phone company. MCI didn't want its servers holding half-finished orders, so Montulli had the browser keep them instead [[6]](#36).

He called it a **cookie**. Netscape's browser supported it in October 1994 [[6]](#36).

<span class="credit">Photo: Lou Montulli, © Peter Adams, [Faces of Open Source](https://www.facesofopensource.com/lou-montulli-2/)</span>

---

## How a Cookie Works

<p class="caption">In the response, on the first visit</p>

```text
Set-Cookie: id=8f3a9c
```

<p class="caption">In every request after that, to the same site</p>

```text
Cookie: id=8f3a9c
```

The server hands out a label, and the browser hands it back with every request to that site, like the `Cookie` line in the [Cat request](#4) [[6]](#36).

---

## The Label Is You

<p class="caption">What the site files under <code>8f3a9c</code> in its database</p>

```text
cart:    running shoes
login:   your account
pages:   /search?q=running+shoes, /shoes/42, /checkout
```

Every request with the label adds to the file. It's AOL's [`AnonID`](#9) again: one number that ties a person's requests together.

---

## Nobody Was Told

![bg right:40%](examples/images/netscape-navigator.png)

Cookies were on by default, and the browser never mentioned them.

The public learned about cookies from a _Financial Times_ article in February 1996 [[6]](#36).

<span class="credit">Screenshot: Netscape Navigator 1.22, by [Indolering](https://commons.wikimedia.org/wiki/File:Netscape_Navigator_1.22_Screenshot.png), CC0</span>

---

# How Can a Website Afford to Be Free?

---

## Ads

- Running a site costs money.
- Ads can pay instead, but an ad shown to everyone is worth little. An ad shown to the right person is worth much more.

---

## 1995: One Cookie, Many Sites

![bg right:30%](examples/images/dwight-merriman.jpg)

- In 1995, Kevin O'Connor and Dwight Merriman started DoubleClick, an ad company. Other sites loaded their ads from DoubleClick's servers [[7]](#37).
- DoubleClick's ad was on every one of those sites, so its cookie was too.

<span class="credit">Photo: Dwight Merriman, by [Megaltoid](https://commons.wikimedia.org/wiki/File:Dwight-merriman.jpg), CC BY-SA 3.0</span>

---

## Your Visible Browsing History

![w:1000](examples/diagrams/visible-history.svg)

The browser sends a cookie back to the server that set it, from any page. So every site with a DoubleClick ad hands DoubleClick `id=123` and the page you're on.

A cookie from a server other than the site you're on is **third-party**.

---

## 2008: The Trick Sells for $3.1 Billion

<p class="caption">What DoubleClick knows about <code>id=123</code></p>

```text
id=123   news.example    /health/diabetes
id=123   shoes.example   /running
id=123   jobs.example    /search?q=quit+my+job
```

DoubleClick used trails like this to pick each visitor's ads. That is [what advertisers pay for because they can target their ads](#2) [[7]](#37).

In 2008, Google bought DoubleClick for $3.1 billion [[7]](#37).

---

## 2022: Your Hospital Told Facebook

<p class="caption">Sent to Facebook when a reporter booked a visit at University Hospitals Cleveland</p>

```text
button:   Schedule Online
doctor:   (the doctor's name)
search:   pregnancy termination
from:     your IP address
```

Facebook's tracker, the Meta Pixel, uses [DoubleClick's trick](#21). _The Markup_ found it on 33 of the top 100 US hospitals' sites, and Facebook's cookie could link the data to your account [[8]](#37).

That October, Advocate Aurora Health told up to 3 million patients their data may have gone to Meta and Google [[9]](#37).

---

# Did Anyone Stop Them?

---

## 2011 and 2018: Europe Makes Rules

2011: the EU required sites to get your consent before storing a cookie, unless it was needed for what you asked for, like a cart. This is the cookie banner [[10]](#38).

2018: the EU's **General Data Protection Regulation** (GDPR) let you ask a company for a copy of what it has on you, or have it deleted [[11]](#38).

---

## 2020: Two Browsers

In January 2020, Google said Chrome would phase out third-party cookies within two years [[12]](#38).

Two months later, [Apple's](#35) Safari started blocking them all by default, the first mainstream browser to do so [[13]](#38). On Safari, DoubleClick's cookie never gets saved, so `id=123` never comes back.

---

## 2023: €1.2 Billion

Meta sent European users' data to its servers in the US, where US government surveillance programs could reach it [[16]](#39).

On May 22, 2023, Ireland's regulator fined Meta a record €1.2 billion and ordered it to stop sending EU users' data to the US [[17]](#39).

---

## 2024: Chrome Keeps Them

In July 2024, Google dropped its plan: instead of blocking third-party cookies, Chrome would ask people whether to keep them [[18]](#39). In April 2025, it dropped the asking too [[19]](#39).

Chrome is made by Google, which bought [DoubleClick](#22). The trick stopped working on Safari. However, it still works on Chrome.

---

# Can They Follow You Without Cookies?

---

## Block Every Cookie

<p class="caption">The <a href="#4">Cat request</a>, with no cookie</p>

<div class="small-code">

```text
GET /wiki/Cat HTTP/1.1
Host: en.wikipedia.org
User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:145.0) Gecko/20100101 Firefox/145.0
Accept-Language: en-US,en;q=0.5
```

</div>

A request still has your browser, your operating system, your languages, and your [IP address](#5).

---

## What Any Page Can Read

```js
console.log(navigator.userAgent);
console.log(navigator.language);
console.log(Intl.DateTimeFormat().resolvedOptions().timeZone);
console.log(screen.width, screen.height);
```

A page's JavaScript can read these too, with no permission prompt. [This page](examples/your-browser.html) shows yours.

---

## Fingerprints

Put them together: IP address, browser, languages, time zone, screen size. It's an imperfect ID, since someone else can match, but it's often one of a kind, like a fingerprint.

In 2010, the Electronic Frontier Foundation checked 470,161 browsers: 83.6% matched no other [[20]](#39). Blocking cookies doesn't block this.

---

## Next Up: What Is TypeScript?

[What Is TypeScript?](../19-typescript/lecture.html)

---

## Appendix: `Referer`

_Referer_ is misspelled. The word is _referrer_.

The misspelling was in Phillip Hallam-Baker's proposal to add the header to HTTP. By the time HTTP's rules were published in 1996, it was too late to fix [[2]](#36). Every browser still sends it spelled wrong.

JavaScript spells it right: `document.referrer`.

---

## Appendix: Ask App Not to Track

Since April 2021, an iPhone app has to ask before tracking you across other companies' apps and websites: **Ask App Not to Track** or **Allow** [[14]](#38).

Meta, which makes [almost all its money from ads](#2), estimated this would cost its business about $10 billion in 2022 [[15]](#38).

---

## References

<div class="references">

[1] "Meta reports fourth quarter and full year 2025 results," Meta Platforms, Menlo Park, CA, USA, Jan. 2026. [Online]. Available: [https://investor.atmeta.com/investor-news/press-release-details/2026/Meta-Reports-Fourth-Quarter-and-Full-Year-2025-Results/default.aspx](https://investor.atmeta.com/investor-news/press-release-details/2026/Meta-Reports-Fourth-Quarter-and-Full-Year-2025-Results/default.aspx)

[2] "HTTP referer," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/HTTP_referer](https://en.wikipedia.org/wiki/HTTP_referer) (accessed Nov. 28, 2026).

[3] "AOL search log release," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/AOL_search_log_release](https://en.wikipedia.org/wiki/AOL_search_log_release) (accessed Nov. 28, 2026).

[4] "500k user session collection," README for the AOL search data, AOL Research, Aug. 2006. [Online]. Available: [https://cim.mcgill.ca/~dudek/206/Logs/AOL_data_README](https://cim.mcgill.ca/~dudek/206/Logs/AOL_data_README) (accessed Dec. 1, 2026).

[5] M. Barbaro and T. Zeller Jr., "A face is exposed for AOL searcher no. 4417749," _The New York Times_, Aug. 9, 2006. [Online]. Available: [https://www.nytimes.com/2006/08/09/technology/09aol.html](https://www.nytimes.com/2006/08/09/technology/09aol.html)

[6] "HTTP cookie," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/HTTP_cookie](https://en.wikipedia.org/wiki/HTTP_cookie) (accessed Nov. 28, 2026).

</div>

---

## References (cont.)

<div class="references">

[7] "DoubleClick," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/DoubleClick](https://en.wikipedia.org/wiki/DoubleClick) (accessed Nov. 28, 2026).

[8] T. Feathers, S. Fondrie-Teitler, A. Waller, and S. Mattu, "Facebook is receiving sensitive medical information from hospital websites," _The Markup_, Jun. 16, 2022. [Online]. Available: [https://themarkup.org/pixel-hunt/2022/06/16/facebook-is-receiving-sensitive-medical-information-from-hospital-websites](https://themarkup.org/pixel-hunt/2022/06/16/facebook-is-receiving-sensitive-medical-information-from-hospital-websites)

[9] "Advocate Aurora Health says pixel data breach may affect 3 million patients," _Becker's Hospital Review_, Oct. 2022. [Online]. Available: [https://www.beckershospitalreview.com/cybersecurity/advocate-aurora-health-says-pixel-data-breach-may-affect-3-million-patients.html](https://www.beckershospitalreview.com/cybersecurity/advocate-aurora-health-says-pixel-data-breach-may-affect-3-million-patients.html)

</div>

---

## References (cont.)

<div class="references">

[10] Directive 2009/136/EC of the European Parliament and of the Council, _Off. J. Eur. Union_, L 337, Nov. 25, 2009. [Online]. Available: [https://eur-lex.europa.eu/eli/dir/2009/136/oj](https://eur-lex.europa.eu/eli/dir/2009/136/oj)

[11] Regulation (EU) 2016/679 (General Data Protection Regulation), _Off. J. Eur. Union_, L 119, Apr. 27, 2016. [Online]. Available: [https://eur-lex.europa.eu/eli/reg/2016/679/oj](https://eur-lex.europa.eu/eli/reg/2016/679/oj)

[12] J. Schuh, "Building a more private web: A path towards making third party cookies obsolete," _Chromium Blog_, Jan. 14, 2020. [Online]. Available: [https://blog.chromium.org/2020/01/building-more-private-web-path-towards.html](https://blog.chromium.org/2020/01/building-more-private-web-path-towards.html)

[13] "Safari in new versions of iOS and macOS includes full third-party cookie blocking," _MacRumors_, Mar. 24, 2020. [Online]. Available: [https://www.macrumors.com/2020/03/24/safari-full-third-party-cookie-blocking](https://www.macrumors.com/2020/03/24/safari-full-third-party-cookie-blocking)

[14] B. Mayo, "What does 'Ask App Not to Track' mean?" _9to5Mac_, Apr. 27, 2021. [Online]. Available: [https://9to5mac.com/2021/04/27/what-does-ask-app-not-to-track-mean/](https://9to5mac.com/2021/04/27/what-does-ask-app-not-to-track-mean/)

[15] "Apple's privacy measures to cost Facebook $10 billion in 2022," _MacRumors_, Feb. 3, 2022. [Online]. Available: [https://www.macrumors.com/2022/02/03/facebook-10-billion-in-2022-apple-measures/](https://www.macrumors.com/2022/02/03/facebook-10-billion-in-2022-apple-measures/)

</div>

---

## References (cont.)

<div class="references">

[16] C. Trueman, "Meta fined $1.3B for violating EU GDPR data transfer rules on privacy," _CSO Online_, May 22, 2023. [Online]. Available: [https://www.csoonline.com/article/575361/meta-fined-13b-for-violating-eu-gdpr-data-transfer-rules-on-privacy.html](https://www.csoonline.com/article/575361/meta-fined-13b-for-violating-eu-gdpr-data-transfer-rules-on-privacy.html)

[17] "Meta fined record €1.2bn by Irish regulator for violating European privacy rules," _The Irish Times_, May 22, 2023. [Online]. Available: [https://www.irishtimes.com/technology/big-tech/2023/05/22/facebook-owner-meta-fined-record-12bn-by-irish-regulator-for-violating-european-privacy-rules](https://www.irishtimes.com/technology/big-tech/2023/05/22/facebook-owner-meta-fined-record-12bn-by-irish-regulator-for-violating-european-privacy-rules)

[18] "Google abandons plans to drop third-party cookies in Chrome," _Computerworld_, Jul. 23, 2024. [Online]. Available: [https://www.computerworld.com/article/3476620/google-abandons-plans-to-drop-third-party-cookies-in-chrome.html](https://www.computerworld.com/article/3476620/google-abandons-plans-to-drop-third-party-cookies-in-chrome.html)

[19] "RIP, Google Privacy Sandbox," _The Register_, Apr. 22, 2025. [Online]. Available: [https://www.theregister.com/2025/04/22/google_privacy_sandbox/](https://www.theregister.com/2025/04/22/google_privacy_sandbox/)

[20] P. Eckersley, "How unique is your web browser?" in _Privacy Enhancing Technologies (PETS 2010)_, Berlin, Germany: Springer, 2010, pp. 1–18, doi: [10.1007/978-3-642-14527-8_1](https://doi.org/10.1007/978-3-642-14527-8_1).

</div>
