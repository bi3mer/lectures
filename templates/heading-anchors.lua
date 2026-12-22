-- Pandoc filter that puts a "#" link after every section heading on a page,
-- so students can copy a link straight to that section. build.sh runs it on
-- every Markdown page (not the decks):
--
--   pandoc ... --lua-filter templates/heading-anchors.lua
--
-- The link points at the id pandoc already gave the heading, so clicking it
-- puts that id in the address bar (syllabus.html#late-policy) with no
-- JavaScript. The page title (the one level-1 heading) gets no link.
-- style.css hides the "#" until the mouse is over the heading.

function Header(el)
  if el.level < 2 or el.identifier == "" then
    return nil
  end

  local label = "Link to this section: " .. pandoc.utils.stringify(el.content)
  local link = pandoc.Link(
    { pandoc.Str("#") },
    "#" .. el.identifier,
    "",
    pandoc.Attr("", { "anchor" }, { { "aria-label", label } })
  )
  el.content:insert(pandoc.Space())
  el.content:insert(link)
  return el
end
