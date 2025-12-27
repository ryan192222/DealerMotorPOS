object Form1: TForm1
  Left = 0
  Top = 0
  Caption = 'Form1'
  ClientHeight = 448
  ClientWidth = 704
  Color = clBtnFace
  Font.Charset = DEFAULT_CHARSET
  Font.Color = clWindowText
  Font.Height = -11
  Font.Name = 'Tahoma'
  Font.Style = []
  OldCreateOrder = False
  PixelsPerInch = 96
  TextHeight = 13
  object Panel1: TPanel
    Left = 0
    Top = 0
    Width = 704
    Height = 43
    Align = alTop
    BevelInner = bvLowered
    TabOrder = 0
    object DBNavigator1: TDBNavigator
      Left = 8
      Top = 10
      Width = 320
      Height = 25
      TabOrder = 0
    end
  end
  object Panel2: TPanel
    Left = 612
    Top = 43
    Width = 92
    Height = 405
    Align = alRight
    BevelInner = bvLowered
    TabOrder = 1
  end
  object Panel3: TPanel
    Left = 0
    Top = 43
    Width = 612
    Height = 405
    Align = alClient
    BevelInner = bvLowered
    TabOrder = 2
  end
  object FDQuery1: TFDQuery
    Left = 328
    Top = 99
  end
  object DataSource1: TDataSource
    DataSet = FDQuery1
    Left = 416
    Top = 123
  end
end
